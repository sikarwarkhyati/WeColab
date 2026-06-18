import { useEffect, useRef, useState } from 'react'
import './App.css'
import BoardCard from './components/boardCard'
import NewBoard from './components/NewBoard'
import { api } from './api'

function App() {
  const [boards, setBoards]   = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError]     = useState(null)
  const dragSource             = useRef(null)

  useEffect(() => {
    api.getBoards()
      .then(setBoards)
      .catch(() => setError('Could not reach the server. Is the Spring Boot backend running on port 8080?'))
      .finally(() => setLoading(false))
  }, [])

  async function handleCreateBoard(board) {
    try {
      const created = await api.createBoard(board)
      setBoards(prev => [...prev, created])
    } catch {
      alert('Failed to create board.')
    }
  }

  async function handleDeleteBoard(id) {
    try {
      await api.deleteBoard(id)
      setBoards(prev => prev.filter(b => b.id !== id))
    } catch {
      alert('Failed to delete board.')
    }
  }

  async function handleAddTask(boardId, taskTitle) {
    try {
      const task = await api.addTask(boardId, taskTitle)
      setBoards(prev => prev.map(b =>
        b.id === boardId ? { ...b, tasks: [...(b.tasks ?? []), task] } : b
      ))
    } catch {
      alert('Failed to add task.')
    }
  }

  function handleDragStart(boardId, taskId) {
    dragSource.current = { boardId, taskId }
  }

  function handleDragEnd() {
    dragSource.current = null
  }

  async function handleDrop(toBoardId) {
    if (!dragSource.current) return
    const { boardId: fromBoardId, taskId } = dragSource.current
    dragSource.current = null
    if (fromBoardId === toBoardId) return

    // Optimistic update so the UI feels instant
    setBoards(prev => {
      const next = prev.map(b => ({ ...b, tasks: [...(b.tasks ?? [])] }))
      const from = next.find(b => b.id === fromBoardId)
      const to   = next.find(b => b.id === toBoardId)
      if (!from || !to) return prev
      const idx = from.tasks.findIndex(t => t.id === taskId)
      if (idx === -1) return prev
      const [moved] = from.tasks.splice(idx, 1)
      to.tasks.push(moved)
      return next
    })

    try {
      await api.moveTask(taskId, toBoardId)
    } catch {
      // Rollback by re-fetching the real state
      api.getBoards().then(setBoards).catch(() => {})
    }
  }

  const navbar = (
    <header className="navbar">
      <div className="navbar-brand">
        <span className="navbar-logo">W</span>
        <span className="navbar-title">WeColab</span>
      </div>
      {!loading && !error && <NewBoard onCreate={handleCreateBoard} />}
    </header>
  )

  if (loading) return (
    <div className="app">
      {navbar}
      <main className="main"><p className="page-status">Loading boards…</p></main>
    </div>
  )

  if (error) return (
    <div className="app">
      {navbar}
      <main className="main"><p className="page-status page-error">{error}</p></main>
    </div>
  )

  return (
    <div className="app">
      {navbar}
      <main className="main">
        <h2 className="section-heading">Your Boards</h2>
        <div className="kanban-board">
          {boards.map(board => (
            <BoardCard
              key={board.id}
              title={board.title}
              color={board.color}
              description={board.description}
              tasks={board.tasks ?? []}
              onDelete={() => handleDeleteBoard(board.id)}
              onAddTask={title => handleAddTask(board.id, title)}
              onDragStart={taskId => handleDragStart(board.id, taskId)}
              onDragEnd={handleDragEnd}
              onDrop={() => handleDrop(board.id)}
            />
          ))}
          {boards.length === 0 && (
            <p className="page-status">No boards yet. Create one to get started!</p>
          )}
        </div>
      </main>
    </div>
  )
}

export default App

import { useState } from 'react'
import DeleteBoard from './DeleteBoard'

const TrashIcon = () => (
  <svg width="13" height="13" viewBox="0 0 16 16" fill="currentColor" aria-hidden="true">
    <path d="M5.5 5.5A.5.5 0 0 1 6 6v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5zm2.5 0a.5.5 0 0 1 .5.5v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5zm3 .5a.5.5 0 0 0-1 0v6a.5.5 0 0 0 1 0V6z"/>
    <path fillRule="evenodd" d="M14.5 3a1 1 0 0 1-1 1H13v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V4h-.5a1 1 0 0 1-1-1V2a1 1 0 0 1 1-1H6a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1h3.5a1 1 0 0 1 1 1v1zM4.118 4 4 4.059V13a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1V4.059L11.882 4H4.118zM2.5 3V2h11v1h-11z"/>
  </svg>
)

const DragHandle = () => (
  <svg width="12" height="12" viewBox="0 0 16 16" fill="currentColor" aria-hidden="true">
    <path d="M7 2a1 1 0 1 1-2 0 1 1 0 0 1 2 0zm3 0a1 1 0 1 1-2 0 1 1 0 0 1 2 0zM7 5a1 1 0 1 1-2 0 1 1 0 0 1 2 0zm3 0a1 1 0 1 1-2 0 1 1 0 0 1 2 0zM7 8a1 1 0 1 1-2 0 1 1 0 0 1 2 0zm3 0a1 1 0 1 1-2 0 1 1 0 0 1 2 0zm-3 3a1 1 0 1 1-2 0 1 1 0 0 1 2 0zm3 0a1 1 0 1 1-2 0 1 1 0 0 1 2 0z"/>
  </svg>
)

function BoardCard({ title, color, description, tasks, onDelete, onAddTask, onDragStart, onDragEnd, onDrop }) {
  const [showConfirm, setShowConfirm] = useState(false)
  const [isAdding, setIsAdding]       = useState(false)
  const [newTask, setNewTask]          = useState('')
  const [isDragOver, setIsDragOver]   = useState(false)

  function handleAddSubmit(e) {
    e.preventDefault()
    if (!newTask.trim()) return
    onAddTask(newTask.trim())
    setNewTask('')
  }

  function handleAddCancel() {
    setIsAdding(false)
    setNewTask('')
  }

  function handleDragOver(e) {
    e.preventDefault()
    setIsDragOver(true)
  }

  function handleDragLeave(e) {
    if (!e.currentTarget.contains(e.relatedTarget)) {
      setIsDragOver(false)
    }
  }

  function handleDrop(e) {
    e.preventDefault()
    setIsDragOver(false)
    onDrop()
  }

  return (
    <>
      <div
        className={`board-column${isDragOver ? ' drag-over' : ''}`}
        onDragOver={handleDragOver}
        onDragLeave={handleDragLeave}
        onDrop={handleDrop}
      >
        {/* Column header */}
        <div className="column-header" style={{ background: color || '#0065ff' }}>
          <h3 className="column-title">{title}</h3>
          <button
            className="column-delete-btn"
            onClick={() => setShowConfirm(true)}
            aria-label={`Delete ${title}`}
          >
            <TrashIcon />
          </button>
        </div>

        {description && <p className="column-desc">{description}</p>}

        {/* Task list */}
        <div className="task-list">
          {tasks.map((task) => (
            <div
              key={task.id}
              className="task-item"
              draggable
              onDragStart={() => onDragStart(task.id)}
              onDragEnd={onDragEnd}
            >
              <span className="task-drag-handle"><DragHandle /></span>
              <span className="task-title">{task.title}</span>
            </div>
          ))}

          {tasks.length === 0 && !isAdding && (
            <p className="task-empty">No tasks yet.</p>
          )}
        </div>

        {/* Inline add form */}
        {isAdding ? (
          <form className="add-task-form" onSubmit={handleAddSubmit}>
            <input
              className="add-task-input"
              type="text"
              placeholder="Enter task title…"
              value={newTask}
              onChange={e => setNewTask(e.target.value)}
              onKeyDown={e => e.key === 'Escape' && handleAddCancel()}
              autoFocus
            />
            <div className="add-task-actions">
              <button type="submit" className="btn btn-create btn-sm">Add</button>
              <button type="button" className="btn-icon-close" onClick={handleAddCancel} aria-label="Cancel">✕</button>
            </div>
          </form>
        ) : (
          <button className="add-item-btn" onClick={() => setIsAdding(true)}>
            <span>+</span> Add item
          </button>
        )}
      </div>

      {showConfirm && (
        <DeleteBoard
          title={title}
          onConfirm={() => { setShowConfirm(false); onDelete() }}
          onCancel={() => setShowConfirm(false)}
        />
      )}
    </>
  )
}

export default BoardCard

const BASE = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api'

async function request(path, options = {}) {
    const res = await fetch(`${BASE}${path}`, {
        headers: { 'Content-Type': 'application/json' },
        ...options,
    })
    if (!res.ok) throw new Error(`API ${res.status}: ${res.statusText}`)
    if (res.status === 204) return null
    return res.json()
}

export const api = {
    getBoards:   ()                    => request('/boards'),
    createBoard: (data)                => request('/boards', { method: 'POST', body: JSON.stringify(data) }),
    deleteBoard: (id)                  => request(`/boards/${id}`, { method: 'DELETE' }),
    addTask:     (boardId, title)      => request(`/boards/${boardId}/tasks`, { method: 'POST', body: JSON.stringify({ title }) }),
    moveTask:    (taskId, toBoardId)   => request(`/tasks/${taskId}/move`, { method: 'PATCH', body: JSON.stringify({ toBoardId }) }),
}

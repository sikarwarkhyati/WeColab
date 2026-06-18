import { useState } from 'react'

const PRESET_COLORS = [
  '#0065ff', '#0747a6', '#00875a', '#006644',
  '#ff5630', '#bf2600', '#6554c0', '#403294',
  '#ff8b00', '#ff991f', '#00b8d9', '#008da6',
]

const DEFAULT_COLOR = PRESET_COLORS[0]

function NewBoard({ onCreate }) {
  const [isOpen, setIsOpen] = useState(false)
  const [title, setTitle] = useState('')
  const [color, setColor] = useState(DEFAULT_COLOR)
  const [description, setDescription] = useState('')
  const [error, setError] = useState('')

  function handleOpen() {
    setIsOpen(true)
  }

  function handleClose() {
    setIsOpen(false)
    setTitle('')
    setColor(DEFAULT_COLOR)
    setDescription('')
    setError('')
  }

  function handleSubmit(e) {
    e.preventDefault()
    if (!title.trim()) {
      setError('Board title is required.')
      return
    }
    onCreate({ title: title.trim(), color, description: description.trim() })
    handleClose()
  }

  return (
    <>
      <button className="btn btn-primary" onClick={handleOpen}>
        + Create
      </button>

      {isOpen && (
        <div className="modal-overlay" onClick={handleClose}>
          <div className="modal" onClick={e => e.stopPropagation()}>
            <div className="modal-header">
              <h2 className="modal-title">Create a new board</h2>
              <button className="modal-close" onClick={handleClose} aria-label="Close">✕</button>
            </div>

            <div className="modal-preview" style={{ background: color }}>
              <span className="modal-preview-text">{title || 'Board title'}</span>
            </div>

            <form className="modal-form" onSubmit={handleSubmit}>
              <div className="form-group">
                <label className="form-label" htmlFor="board-title">
                  Title <span className="required">*</span>
                </label>
                <input
                  id="board-title"
                  className={`form-input${error ? ' input-error' : ''}`}
                  type="text"
                  placeholder="e.g. Sprint planning"
                  value={title}
                  onChange={e => { setTitle(e.target.value); setError('') }}
                  autoFocus
                />
                {error && <p className="error-msg">{error}</p>}
              </div>

              <div className="form-group">
                <label className="form-label">Color</label>
                <div className="color-swatches">
                  {PRESET_COLORS.map(c => (
                    <button
                      key={c}
                      type="button"
                      className={`swatch${color === c ? ' swatch-selected' : ''}`}
                      style={{ background: c }}
                      onClick={() => setColor(c)}
                      aria-label={c}
                    />
                  ))}
                </div>
              </div>

              <div className="form-group">
                <label className="form-label" htmlFor="board-desc">Description</label>
                <textarea
                  id="board-desc"
                  className="form-input form-textarea"
                  placeholder="What is this board about? (optional)"
                  value={description}
                  onChange={e => setDescription(e.target.value)}
                  rows={3}
                />
              </div>

              <div className="modal-actions">
                <button type="button" className="btn btn-secondary" onClick={handleClose}>
                  Cancel
                </button>
                <button type="submit" className="btn btn-create">
                  Create board
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </>
  )
}

export default NewBoard

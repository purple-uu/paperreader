import request from './request'

export const listDocuments = () => request.get('/documents')

export const uploadDocument = (formData) =>
  request.post('/documents', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })

export const deleteDocument = (id) => request.delete(`/documents/${id}`)

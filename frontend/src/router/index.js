import { createRouter, createWebHistory } from 'vue-router'
import UserList from '../views/UserList.vue'
import DocumentList from '../views/DocumentList.vue'

const routes = [
  { path: '/', redirect: '/users' },
  { path: '/users', component: UserList },
  { path: '/documents', component: DocumentList }
]

export default createRouter({ history: createWebHistory(), routes })

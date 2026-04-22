import { createRouter, createWebHistory } from 'vue-router';

const routes = [
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('@/views/admin/Admin.vue')
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/Login.vue')
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

export default router;
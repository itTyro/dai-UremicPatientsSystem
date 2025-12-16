import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import PatientHome from '../views/patient/Home.vue'
import AdminHome from '../views/admin/Home.vue'

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', component: Login },
  // 患者端
  { path: '/patient', redirect: '/patient/health', component: PatientHome, children: [
    { path: 'health', component: () => import('../views/patient/HealthRecord.vue') },
    { path: 'message', component: () => import('../views/patient/Message.vue') },
    { path: 'knowledge', component: () => import('../views/patient/Knowledge.vue') },
    { path: 'appointment', component: () => import('../views/patient/Appointment.vue') },
    { path: 'profile', component: () => import('../views/patient/Profile.vue') },
  ]},
  // 管理端
  { path: '/admin', redirect: '/admin/analysis', component: AdminHome, children: [
    { path: 'analysis', component: () => import('../views/admin/Analysis.vue') },
    { path: 'users', component: () => import('../views/admin/UserList.vue') },
    { path: 'records', component: () => import('../views/admin/HealthRecordList.vue') },
    { path: 'appointments', component: () => import('../views/admin/AppointmentList.vue') },
    { path: 'knowledge', component: () => import('../views/admin/KnowledgeManage.vue') },
    { path: 'message', component: () => import('../views/admin/MessageManage.vue') },
    { path: 'warning', component: () => import('../views/admin/Warning.vue') },
  ]},
  {
    path: '/doctor',
    component: () => import('@/views/doctor/Index.vue'),
    children: [
      {
        path: '',
        component: () => import('@/views/admin/Analysis.vue')
      },
      { path: 'records', component: () => import('../views/admin/HealthRecordList.vue') },
    { path: 'appointments', component: () => import('../views/admin/AppointmentList.vue') },
    { path: 'knowledge', component: () => import('../views/admin/KnowledgeManage.vue') },
    { path: 'message', component: () => import('../views/admin/MessageManage.vue') },
    { path: 'warning', component: () => import('../views/admin/Warning.vue') },
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router

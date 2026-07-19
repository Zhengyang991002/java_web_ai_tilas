import { createRouter, createWebHistory } from 'vue-router'
import ClazzView from '../views/clazz/index.vue'
import DeptView from '../views/dept/index.vue'
import EmpView from '../views/emp/index.vue'
import IndexView from '../views/index/index.vue'
import LogView from '../views/log/index.vue'
import LayoutView from '../views/layout/index.vue'
import LoginView from '../views/login/index.vue'
import StuReportView from '../views/report/stu/index.vue'
import EmpReportView from '../views/report/emp/index.vue'
import StuView from '../views/stu/index.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'layout',
      component: LayoutView,
      redirect: '/index',
      children: [
        {
          path: 'clazz',
          name: 'clazz',
          component: ClazzView
        },
        {
          path: 'dept',
          name: 'dept',
          component: DeptView
        },
        {
          path: 'emp',
          name: 'emp',
          component: EmpView
        },
        {
          path: 'stu',
          name: 'stu',
          component: StuView
        },
        {
          path: 'index',
          name: 'index',
          component: IndexView
        },
        { 
          path: 'empReport',
          name: 'empReport',
          component: EmpReportView
        },
        {
          path: 'stuReport',
          name: 'stuReport',
          component: StuReportView
        },
        {
          path: 'log',
          name: 'log',
          component: LogView
        },
      ]
        

    },
    {
      path: '/login',
      name: 'login',
      component: LoginView
    }
  ]
})

export default router

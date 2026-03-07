const routes = [
  {
    path: '/recruit/candidate',
    name: 'recruit-candidate',
    component: () => import('@/views/recruit/candidate/index.vue'),
    meta: {
      title: '应聘者管理',
      icon: 'ep:user'
    }
  },
  {
    path: '/recruit/candidate/create',
    name: 'recruit-candidate-create',
    component: () => import('@/views/recruit/candidate/form.vue'),
    meta: {
      title: '新增应聘者',
      hideMenu: true
    }
  },
  {
    path: '/recruit/candidate/:id',
    name: 'recruit-candidate-detail',
    component: () => import('@/views/recruit/candidate/form.vue'),
    meta: {
      title: '应聘者详情',
      hideMenu: true
    }
  },
  {
    path: '/recruit/jd',
    name: 'recruit-jd',
    component: () => import('@/views/recruit/jd/index.vue'),
    meta: {
      title: '职位管理',
      icon: 'ep:briefcase'
    }
  },
  {
    path: '/recruit/jd/create',
    name: 'recruit-jd-create',
    component: () => import('@/views/recruit/jd/[id].vue'),
    meta: {
      title: '新增职位',
      hideMenu: true
    }
  },
  {
    path: '/recruit/jd/:id',
    name: 'recruit-jd-detail',
    component: () => import('@/views/recruit/jd/[id].vue'),
    meta: {
      title: '职位详情',
      hideMenu: true
    }
  },
  {
    path: '/recruit/resume',
    name: 'recruit-resume',
    component: () => import('@/views/recruit/resume/index.vue'),
    meta: {
      title: '简历管理',
      icon: 'ep:document'
    }
  },
  {
    path: '/recruit/resume/create',
    name: 'recruit-resume-create',
    component: () => import('@/views/recruit/resume/components/ResumeFormDialog.vue'),
    meta: {
      title: '新增简历',
      hideMenu: true
    },
    props: { mode: 'page' }
  },
  {
    path: '/recruit/resume/:id',
    name: 'recruit-resume-detail',
    component: () => import('@/views/recruit/resume/components/ResumeFormDialog.vue'),
    meta: {
      title: '简历详情',
      hideMenu: true
    },
    props: { mode: 'page' }
  }
]

export default routes

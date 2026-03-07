import { Layout } from '@/utils/routerHelper'
import { t } from '@/hooks/web/useI18n'

const Knowledge = () => import('@/views/knowledges/index.vue')

const knowledgeRouter = {
  path: '/knowledge',
  component: Layout,
  name: 'Knowledge',
  meta: {
    title: t('router.knowledge'),
    icon: 'ep:notebook'
  },
  children: [
    {
      path: 'index',
      component: Knowledge,
      name: 'KnowledgeIndex',
      meta: {
        title: t('router.knowledge'),
        icon: 'ep:notebook',
        noCache: true
      }
    }
  ]
}

export default knowledgeRouter

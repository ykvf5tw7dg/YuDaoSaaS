<!--
  组织树选择组件（通用复用）

  功能：搜索输入框 + 组织树，支持点击同一节点取消选中
  Events:
    node-click(orgId: number | undefined) — 点击节点后触发，取消选中时传 undefined
  Expose:
    reset() / setCurrent(orgId)
-->
<template>
  <div class="h-full">
    <el-input v-model="filterText" class="p-[15px]" clearable :placeholder="filterPlaceholder">
      <template #prefix>
        <Icon icon="ep:search" />
      </template>
    </el-input>
    <el-scrollbar class="!h-[calc(100%-32px-30px)]">
      <el-tree
        ref="treeRef"
        :data="orgTree"
        :expand-on-click-node="false"
        :filter-node-method="filterNode"
        :props="treeProps"
        default-expand-all
        highlight-current
        node-key="orgId"
        @node-click="handleNodeClick"
      />
    </el-scrollbar>
  </div>
</template>

<script setup lang="ts">
import { ElTree } from 'element-plus'
import * as OrgApi from '@/api/system/org'
import { handleTree } from '@/utils/tree'

defineOptions({ name: 'OrgTreeSelect' })

withDefaults(
  defineProps<{
    filterPlaceholder?: string
  }>(),
  {
    filterPlaceholder: '请输入组织名称'
  }
)

const emit = defineEmits<{
  'node-click': [orgId: number | undefined]
}>()

const filterText = ref('')
const orgTree = ref<OrgApi.OrgVO[]>([])
const treeRef = ref<InstanceType<typeof ElTree>>()
const treeProps = {
  children: 'children',
  label: 'orgName'
}
let currentNodeId: number | null = null

const loadTree = async () => {
  const res = await OrgApi.getSimpleOrgList()
  orgTree.value = handleTree(res as unknown as Tree[], 'orgId', 'parentId', 'children') as OrgApi.OrgVO[]
}

const filterNode = (name: string, data: OrgApi.OrgVO) => {
  if (!name) return true
  return data.orgName.includes(name)
}

watch(filterText, (val) => {
  treeRef.value?.filter(val)
})

const handleNodeClick = (row: OrgApi.OrgVO) => {
  if (currentNodeId === row.orgId) {
    treeRef.value?.setCurrentKey(undefined)
    currentNodeId = null
    emit('node-click', undefined)
  } else {
    currentNodeId = row.orgId || null
    emit('node-click', row.orgId)
  }
}

const reset = () => {
  currentNodeId = null
  filterText.value = ''
  treeRef.value?.setCurrentKey(undefined)
}

const setCurrent = (orgId: number) => {
  treeRef.value?.setCurrentKey(orgId)
}

defineExpose({ reset, setCurrent })

onMounted(async () => {
  await loadTree()
})
</script>

import dayjs from 'dayjs'

export type OrgNode = {
  orgId: number
  parentId: number
  orgName: string
  children?: OrgNode[]
}

export const orgTreeMock: OrgNode[] = [
  {
    orgId: 1,
    parentId: 0,
    orgName: 'PHAMS 集团',
    children: [
      {
        orgId: 11,
        parentId: 1,
        orgName: '股份上饶',
        children: [
          { orgId: 111, parentId: 11, orgName: '制造一部' },
          { orgId: 112, parentId: 11, orgName: '制造二部' },
          { orgId: 113, parentId: 11, orgName: '品质部' }
        ]
      },
      {
        orgId: 12,
        parentId: 1,
        orgName: '科技上饶',
        children: [
          { orgId: 121, parentId: 12, orgName: '研发中心' },
          { orgId: 122, parentId: 12, orgName: '测试中心' }
        ]
      },
      {
        orgId: 13,
        parentId: 1,
        orgName: '苏州协益',
        children: [
          { orgId: 131, parentId: 13, orgName: '装配车间' },
          { orgId: 132, parentId: 13, orgName: '设备工程' }
        ]
      }
    ]
  }
]

export const attendancePlaces = ['全部归属地', '股份上饶', '科技上饶', '股份杭分', '智能电子', '苏州协益']

export const employeeOptions = [
  { id: 1, name: '张敏', attendanceNo: '1001', orgId: 111, company: '股份上饶', deptName: '制造一部' },
  { id: 2, name: '李浩', attendanceNo: '1002', orgId: 112, company: '股份上饶', deptName: '制造二部' },
  { id: 3, name: '陈晨', attendanceNo: '1003', orgId: 113, company: '股份上饶', deptName: '品质部' },
  { id: 4, name: '王悦', attendanceNo: '2001', orgId: 121, company: '科技上饶', deptName: '研发中心' },
  { id: 5, name: '赵宁', attendanceNo: '3001', orgId: 131, company: '苏州协益', deptName: '装配车间' }
]

export const approvalStatuses = ['全部', '审批中', '已通过', '已驳回', '已撤销', '通过后撤销']
export const leaveTypes = ['全部', '年假', '事假', '病假', '育儿假', '调休']
export const overtimeTypes = ['全部', '公休日加班', '节假日加班', '平时加班', '项目加班']
export const exceptionTypes = ['全部', '迟到', '早退', '缺卡', '旷工']
export const processStatuses = ['全部', '未处理', '已处理']

export const shiftOptions = ['白班 A', '白班 B', '夜班 N1', '弹性班 FLEX', '休息 REST']

export const makeTimeRange = (days = 7) => [
  dayjs().subtract(days, 'day').format('YYYY-MM-DD'),
  dayjs().format('YYYY-MM-DD')
]

export const getOrgNameById = (orgId?: number) => {
  const loop = (nodes: OrgNode[]): string => {
    for (const item of nodes) {
      if (item.orgId === orgId) return item.orgName
      if (item.children?.length) {
        const child = loop(item.children)
        if (child) return child
      }
    }
    return ''
  }
  return loop(orgTreeMock)
}

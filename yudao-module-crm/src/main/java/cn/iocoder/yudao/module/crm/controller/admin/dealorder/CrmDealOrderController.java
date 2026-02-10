package cn.iocoder.yudao.module.crm.controller.admin.dealorder;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.number.NumberUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderArchiveReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderSaveReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.business.CrmBusinessDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.contact.CrmContactDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.customer.CrmCustomerDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.dealorder.CrmDealOrderDO;
import cn.iocoder.yudao.module.crm.service.business.CrmBusinessService;
import cn.iocoder.yudao.module.crm.service.contact.CrmContactService;
import cn.iocoder.yudao.module.crm.service.customer.CrmCustomerService;
import cn.iocoder.yudao.module.crm.service.dealorder.CrmDealOrderService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;
import static cn.iocoder.yudao.framework.common.util.collection.MapUtils.findAndThen;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - CRM 成交订单")
@RestController
@RequestMapping("/crm/deal-order")
@Validated
public class CrmDealOrderController {

    @Resource
    private CrmDealOrderService dealOrderService;
    @Resource
    private CrmCustomerService customerService;
    @Resource
    private CrmBusinessService businessService;
    @Resource
    private CrmContactService contactService;

    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;

    @PostMapping("/create")
    @Operation(summary = "创建成交订单")
    @PreAuthorize("@ss.hasPermission('crm:deal-order:create')")
    public CommonResult<Long> createDealOrder(@Valid @RequestBody CrmDealOrderSaveReqVO createReqVO) {
        return success(dealOrderService.createDealOrder(createReqVO, getLoginUserId()));
    }

    @PutMapping("/update")
    @Operation(summary = "更新成交订单")
    @PreAuthorize("@ss.hasPermission('crm:deal-order:update')")
    public CommonResult<Boolean> updateDealOrder(@Valid @RequestBody CrmDealOrderSaveReqVO updateReqVO) {
        dealOrderService.updateDealOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除成交订单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:deal-order:delete')")
    public CommonResult<Boolean> deleteDealOrder(@RequestParam("id") Long id) {
        dealOrderService.deleteDealOrder(id);
        return success(true);
    }

    @PutMapping("/archive")
    @Operation(summary = "归档/取消归档成交订单")
    @PreAuthorize("@ss.hasPermission('crm:deal-order:archive')")
    public CommonResult<Boolean> archiveDealOrder(@Valid @RequestBody CrmDealOrderArchiveReqVO reqVO) {
        dealOrderService.archiveDealOrder(reqVO);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得成交订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:deal-order:query')")
    public CommonResult<CrmDealOrderRespVO> getDealOrder(@RequestParam("id") Long id) {
        CrmDealOrderDO dealOrder = dealOrderService.getDealOrder(id);
        return success(buildDealOrderDetail(dealOrder));
    }

    @GetMapping("/page")
    @Operation(summary = "获得成交订单分页")
    @PreAuthorize("@ss.hasPermission('crm:deal-order:query')")
    public CommonResult<PageResult<CrmDealOrderRespVO>> getDealOrderPage(@Valid CrmDealOrderPageReqVO pageReqVO) {
        PageResult<CrmDealOrderDO> pageResult = dealOrderService.getDealOrderPage(pageReqVO, getLoginUserId());
        return success(new PageResult<>(buildDealOrderDetailList(pageResult.getList()), pageResult.getTotal()));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出成交订单 Excel")
    @PreAuthorize("@ss.hasPermission('crm:deal-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDealOrderExcel(@Valid CrmDealOrderPageReqVO exportReqVO,
                                     HttpServletResponse response) throws IOException {
        PageResult<CrmDealOrderDO> pageResult = dealOrderService.getDealOrderPage(exportReqVO, getLoginUserId());
        ExcelUtils.write(response, "成交订单.xls", "数据", CrmDealOrderRespVO.class,
                buildDealOrderDetailList(pageResult.getList()));
    }

    private CrmDealOrderRespVO buildDealOrderDetail(CrmDealOrderDO dealOrder) {
        if (dealOrder == null) {
            return null;
        }
        return buildDealOrderDetailList(Collections.singletonList(dealOrder)).get(0);
    }

    private List<CrmDealOrderRespVO> buildDealOrderDetailList(List<CrmDealOrderDO> dealOrderList) {
        if (CollUtil.isEmpty(dealOrderList)) {
            return Collections.emptyList();
        }
        // 1.1 客户列表
        Map<Long, CrmCustomerDO> customerMap = customerService.getCustomerMap(
                convertSet(dealOrderList, CrmDealOrderDO::getCustomerId));
        // 1.2 创建人、负责人列表
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertListByFlatMap(dealOrderList,
                order -> Stream.of(NumberUtils.parseLong(order.getCreator()), order.getOwnerUserId())));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        // 1.3 联系人列表
        Map<Long, CrmContactDO> contactMap = convertMap(contactService.getContactList(
                convertSet(dealOrderList, CrmDealOrderDO::getContactId)), CrmContactDO::getId);
        // 1.4 商机列表
        Map<Long, CrmBusinessDO> businessMap = businessService.getBusinessMap(
                convertSet(dealOrderList, CrmDealOrderDO::getBusinessId));

        // 2. 拼接结果
        return BeanUtils.toBean(dealOrderList, CrmDealOrderRespVO.class, dealOrderVO -> {
            // 2.1 客户信息
            findAndThen(customerMap, dealOrderVO.getCustomerId(),
                    customer -> dealOrderVO.setCustomerName(customer.getName()));
            // 2.2 用户信息
            findAndThen(userMap, NumberUtils.parseLong(dealOrderVO.getCreator()),
                    user -> dealOrderVO.setCreatorName(user.getNickname()));
            findAndThen(userMap, dealOrderVO.getOwnerUserId(), user -> {
                dealOrderVO.setOwnerUserName(user.getNickname());
                findAndThen(deptMap, user.getDeptId(), dept -> dealOrderVO.setOwnerUserDeptName(dept.getName()));
            });
            // 2.3 联系人信息
            findAndThen(contactMap, dealOrderVO.getContactId(),
                    contact -> dealOrderVO.setContactName(contact.getName()));
            // 2.4 商机信息
            findAndThen(businessMap, dealOrderVO.getBusinessId(),
                    business -> dealOrderVO.setBusinessName(business.getName()));
        });
    }

}

package cn.iocoder.yudao.module.haoka.service.superiorapilog;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapilog.SuperiorApiLogDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.superiorapilog.SuperiorApiLogMapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.*;
import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.*;
import static cn.iocoder.yudao.framework.common.util.object.ObjectUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link SuperiorApiLogServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(SuperiorApiLogServiceImpl.class)
public class SuperiorApiLogServiceImplTest extends BaseDbUnitTest {

    @Resource
    private SuperiorApiLogServiceImpl superiorApiLogService;

    @Resource
    private SuperiorApiLogMapper superiorApiLogMapper;

    @Test
    public void testCreateSuperiorApiLog_success() {
        // 准备参数
        SuperiorApiLogSaveReqVO createReqVO = randomPojo(SuperiorApiLogSaveReqVO.class).setId(null);

        // 调用
        Long superiorApiLogId = superiorApiLogService.createSuperiorApiLog(createReqVO);
        // 断言
        assertNotNull(superiorApiLogId);
        // 校验记录的属性是否正确
        SuperiorApiLogDO superiorApiLog = superiorApiLogMapper.selectById(superiorApiLogId);
        assertPojoEquals(createReqVO, superiorApiLog, "id");
    }

    @Test
    public void testUpdateSuperiorApiLog_success() {
        // mock 数据
        SuperiorApiLogDO dbSuperiorApiLog = randomPojo(SuperiorApiLogDO.class);
        superiorApiLogMapper.insert(dbSuperiorApiLog);// @Sql: 先插入出一条存在的数据
        // 准备参数
        SuperiorApiLogSaveReqVO updateReqVO = randomPojo(SuperiorApiLogSaveReqVO.class, o -> {
            o.setId(dbSuperiorApiLog.getId()); // 设置更新的 ID
        });

        // 调用
        superiorApiLogService.updateSuperiorApiLog(updateReqVO);
        // 校验是否更新正确
        SuperiorApiLogDO superiorApiLog = superiorApiLogMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, superiorApiLog);
    }

    @Test
    public void testUpdateSuperiorApiLog_notExists() {
        // 准备参数
        SuperiorApiLogSaveReqVO updateReqVO = randomPojo(SuperiorApiLogSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> superiorApiLogService.updateSuperiorApiLog(updateReqVO), SUPERIOR_API_LOG_NOT_EXISTS);
    }

    @Test
    public void testDeleteSuperiorApiLog_success() {
        // mock 数据
        SuperiorApiLogDO dbSuperiorApiLog = randomPojo(SuperiorApiLogDO.class);
        superiorApiLogMapper.insert(dbSuperiorApiLog);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbSuperiorApiLog.getId();

        // 调用
        superiorApiLogService.deleteSuperiorApiLog(id);
       // 校验数据不存在了
       assertNull(superiorApiLogMapper.selectById(id));
    }

    @Test
    public void testDeleteSuperiorApiLog_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> superiorApiLogService.deleteSuperiorApiLog(id), SUPERIOR_API_LOG_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSuperiorApiLogPage() {
       // mock 数据
       SuperiorApiLogDO dbSuperiorApiLog = randomPojo(SuperiorApiLogDO.class, o -> { // 等会查询到
           o.setHaokaSuperiorApiId(null);
           o.setHaokaOrderId(null);
           o.setHaokaProductId(null);
           o.setTime(null);
           o.setApiType(null);
           o.setUrl(null);
           o.setParam(null);
           o.setResponse(null);
           o.setSuccess(null);
           o.setInnerNote(null);
           o.setErrorInfo(null);
           o.setDeptId(null);
           o.setCreateTime(null);
       });
       superiorApiLogMapper.insert(dbSuperiorApiLog);
       // 测试 haokaSuperiorApiId 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setHaokaSuperiorApiId(null)));
       // 测试 haokaOrderId 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setHaokaOrderId(null)));
       // 测试 haokaProductId 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setHaokaProductId(null)));
       // 测试 time 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setTime(null)));
       // 测试 apiType 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setApiType(null)));
       // 测试 url 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setUrl(null)));
       // 测试 param 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setParam(null)));
       // 测试 response 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setResponse(null)));
       // 测试 success 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setSuccess(null)));
       // 测试 innerNote 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setInnerNote(null)));
       // 测试 errorInfo 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setErrorInfo(null)));
       // 测试 deptId 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setDeptId(null)));
       // 测试 createTime 不匹配
       superiorApiLogMapper.insert(cloneIgnoreId(dbSuperiorApiLog, o -> o.setCreateTime(null)));
       // 准备参数
       SuperiorApiLogPageReqVO reqVO = new SuperiorApiLogPageReqVO();
       reqVO.setHaokaSuperiorApiId(null);
       reqVO.setHaokaOrderId(null);
       reqVO.setHaokaProductId(null);
       reqVO.setTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setApiType(null);
       reqVO.setUrl(null);
       reqVO.setParam(null);
       reqVO.setResponse(null);
       reqVO.setSuccess(null);
       reqVO.setInnerNote(null);
       reqVO.setErrorInfo(null);
       reqVO.setDeptId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<SuperiorApiLogDO> pageResult = superiorApiLogService.getSuperiorApiLogPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbSuperiorApiLog, pageResult.getList().get(0));
    }

}

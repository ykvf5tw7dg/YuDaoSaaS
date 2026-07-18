package cn.iocoder.yudao.module.report.service.goview.assets;

import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsImportReqVO;
import cn.iocoder.yudao.module.report.convert.goview.assets.GoViewAssetsConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.assets.GoViewAssetsDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.assets.GoViewAssetsMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_ASSETS_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 资源管理 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewAssetsServiceImpl implements GoViewAssetsService {

    @Resource
    private GoViewAssetsMapper goViewAssetsMapper;

    @Override
    public Long createAssets(GoViewAssetsSaveReqVO reqVO) {
        GoViewAssetsDO assets = GoViewAssetsConvert.INSTANCE.convert(reqVO);
        goViewAssetsMapper.insert(assets);
        return assets.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int importAssets(GoViewAssetsImportReqVO reqVO) {
        reqVO.getItems().forEach(item -> {
            if (item.getSourceKey() == null || item.getSourceKey().isBlank()) {
                String identity = item.getSourceUrl() != null ? item.getSourceUrl()
                        : item.getAssetsUrl() != null ? item.getAssetsUrl() : item.getAssetsName();
                item.setSourceKey(UUID.nameUUIDFromBytes(identity.getBytes(StandardCharsets.UTF_8)).toString());
            }
        });
        List<String> sourceKeys = reqVO.getItems().stream()
                .map(GoViewAssetsSaveReqVO::getSourceKey)
                .filter(Objects::nonNull)
                .filter(key -> !key.isBlank())
                .distinct()
                .collect(Collectors.toList());
        Map<String, GoViewAssetsDO> existingBySourceKey = sourceKeys.isEmpty()
                ? new HashMap<>()
                : new HashMap<>(goViewAssetsMapper.selectList(Wrappers.<GoViewAssetsDO>lambdaQuery()
                        .eq(GoViewAssetsDO::getWorkspaceId, reqVO.getWorkspaceId())
                        .in(GoViewAssetsDO::getSourceKey, sourceKeys))
                        .stream().collect(Collectors.toMap(GoViewAssetsDO::getSourceKey,
                                Function.identity(), (left, right) -> left)));
        for (GoViewAssetsSaveReqVO item : reqVO.getItems()) {
            item.setWorkspaceId(reqVO.getWorkspaceId());
            GoViewAssetsDO assets = GoViewAssetsConvert.INSTANCE.convert(item);
            GoViewAssetsDO existing = item.getSourceKey() == null ? null : existingBySourceKey.get(item.getSourceKey());
            if (existing == null) {
                goViewAssetsMapper.insert(assets);
                existingBySourceKey.put(item.getSourceKey(), assets);
            } else {
                assets.setId(existing.getId());
                goViewAssetsMapper.updateById(assets);
            }
        }
        return reqVO.getItems().size();
    }

    @Override
    public void updateAssets(GoViewAssetsSaveReqVO reqVO) {
        validateAssetsExists(reqVO.getId());
        GoViewAssetsDO updateObj = GoViewAssetsConvert.INSTANCE.convert(reqVO);
        goViewAssetsMapper.updateById(updateObj);
    }

    @Override
    public void deleteAssets(Long id) {
        validateAssetsExists(id);
        goViewAssetsMapper.deleteById(id);
    }

    @Override
    public GoViewAssetsDO getAssets(Long id) {
        return goViewAssetsMapper.selectById(id);
    }

    @Override
    public List<GoViewAssetsDO> getAssetsList(Long workspaceId) {
        return goViewAssetsMapper.selectList(Wrappers.<GoViewAssetsDO>lambdaQuery()
                .eq(workspaceId != null, GoViewAssetsDO::getWorkspaceId, workspaceId)
                .orderByAsc(GoViewAssetsDO::getSort)
                .orderByDesc(GoViewAssetsDO::getUpdateTime));
    }

    private void validateAssetsExists(Long id) {
        if (goViewAssetsMapper.selectById(id) == null) {
            throw exception(GO_VIEW_ASSETS_NOT_EXISTS);
        }
    }
}

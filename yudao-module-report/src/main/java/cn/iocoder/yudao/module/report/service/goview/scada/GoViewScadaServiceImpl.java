package cn.iocoder.yudao.module.report.service.goview.scada;

import cn.iocoder.yudao.module.report.controller.admin.goview.scada.vo.GoViewScadaSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.scada.GoViewScadaConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.scada.GoViewScadaDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.scada.GoViewScadaMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.net.URI;
import java.net.Socket;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.report.config.DatasourceSecurityConfig;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_SCADA_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 组态设备 Service 实现类
 *
 * 对标 avue-data blade_visual_scada，提供组态设备的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewScadaServiceImpl implements GoViewScadaService {

    @Resource
    private GoViewScadaMapper goViewScadaMapper;

    @Override
    public Long createScada(GoViewScadaSaveReqVO reqVO) {
        GoViewScadaDO scada = GoViewScadaConvert.INSTANCE.convert(reqVO);
        goViewScadaMapper.insert(scada);
        return scada.getId();
    }

    @Override
    public void updateScada(GoViewScadaSaveReqVO reqVO) {
        validateScadaExists(reqVO.getId());
        GoViewScadaDO updateObj = GoViewScadaConvert.INSTANCE.convert(reqVO);
        goViewScadaMapper.updateById(updateObj);
    }

    @Override
    public void deleteScada(Long id) {
        validateScadaExists(id);
        goViewScadaMapper.deleteById(id);
    }

    @Override
    public GoViewScadaDO getScada(Long id) {
        return goViewScadaMapper.selectById(id);
    }

    @Override
    public List<GoViewScadaDO> getScadaList() {
        return goViewScadaMapper.selectList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean testConnection(Long id) {
        GoViewScadaDO scada = goViewScadaMapper.selectById(id);
        if (scada == null) throw exception(GO_VIEW_SCADA_NOT_EXISTS);
        boolean success = false;
        try {
            Map<String, Object> params = JsonUtils.parseObject(scada.getParams(), Map.class);
            if (params == null) throw new IllegalArgumentException("扩展参数需配置 url 或 healthUrl");
            String healthUrl = params.get("healthUrl") == null ? null : String.valueOf(params.get("healthUrl"));
            if (healthUrl != null) {
                URI uri = URI.create(healthUrl); DatasourceSecurityConfig.validateRemoteUri(uri);
                HttpResponse<Void> response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build()
                        .send(HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(10)).GET().build(), HttpResponse.BodyHandlers.discarding());
                success = response.statusCode() >= 200 && response.statusCode() < 400;
            } else {
                URI uri = URI.create(String.valueOf(params.get("url")));
                String host = uri.getHost(); int port = uri.getPort();
                if (host == null || port <= 0) throw new IllegalArgumentException("url 需包含主机和端口，例如 tcp://broker.example.com:1883");
                DatasourceSecurityConfig.validateRemoteUri(URI.create("http://" + host));
                try (Socket socket = new Socket()) { socket.connect(new java.net.InetSocketAddress(host, port), 5000); success = true; }
            }
        } catch (Exception ex) {
            log.warn("GoView SCADA 设备连接测试失败, id={}", id, ex);
        }
        scada.setDeviceStatus(success ? 1 : 0); goViewScadaMapper.updateById(scada);
        return success;
    }

    private void validateScadaExists(Long id) {
        if (goViewScadaMapper.selectById(id) == null) {
            throw exception(GO_VIEW_SCADA_NOT_EXISTS);
        }
    }
}

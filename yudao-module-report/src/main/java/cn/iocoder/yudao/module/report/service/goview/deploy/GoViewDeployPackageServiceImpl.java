package cn.iocoder.yudao.module.report.service.goview.deploy;

import cn.iocoder.yudao.module.report.controller.admin.goview.deploy.vo.GoViewDeployPackageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.deploy.GoViewDeployPackageDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.deploy.GoViewDeployPackageMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 部署包 Service 实现类
 */
@Service
@Validated
@Slf4j
public class GoViewDeployPackageServiceImpl implements GoViewDeployPackageService {

    @Resource
    private GoViewDeployPackageMapper goViewDeployPackageMapper;
    @Resource private GoViewProjectMapper goViewProjectMapper;

    @Override
    public GoViewDeployPackageDO deployPackage(GoViewDeployPackageReqVO reqVO) {
        GoViewDeployPackageDO deployPackage = GoViewDeployPackageDO.builder()
                .projectId(reqVO.getId())
                .mode(reqVO.getMode())
                .versionMode(reqVO.getVersionMode())
                .status(1)
                .build();
        goViewDeployPackageMapper.insert(deployPackage);
        deployPackage.setFileUrl("/report/go-view/project/package/download?id=" + deployPackage.getId());
        goViewDeployPackageMapper.updateById(deployPackage);
        return deployPackage;
    }

    @Override
    public List<GoViewDeployPackageDO> getPackageList(Long projectId) {
        return goViewDeployPackageMapper.selectList(
                GoViewDeployPackageDO::getProjectId, projectId);
    }

    @Override
    public void writePackage(Long id, OutputStream outputStream) {
        GoViewDeployPackageDO pkg = goViewDeployPackageMapper.selectById(id);
        if (pkg == null) throw exception(GO_VIEW_DEPLOY_PACKAGE_NOT_EXISTS);
        GoViewProjectDO project = goViewProjectMapper.selectById(pkg.getProjectId());
        if (project == null) throw exception(GO_VIEW_PROJECT_NOT_EXISTS);
        try (ZipOutputStream zip = new ZipOutputStream(outputStream, StandardCharsets.UTF_8)) {
            write(zip, "project.json", project.getContent() == null ? "{}" : project.getContent());
            write(zip, "index.html", offlineHtml(project.getName()));
            write(zip, "README.txt", "GoView 离线部署包\n将目录部署到任意静态 Web 服务器。index.html 与 project.json 必须保持同级。\n");
        } catch (java.io.IOException ex) {
            throw new IllegalStateException("部署包生成失败", ex);
        }
    }

    private void write(ZipOutputStream zip, String name, String content) throws java.io.IOException {
        zip.putNextEntry(new ZipEntry(name)); zip.write(content.getBytes(StandardCharsets.UTF_8)); zip.closeEntry();
    }

    private String offlineHtml(String title) {
        return "<!doctype html><html><head><meta charset='utf-8'><meta name='viewport' content='width=device-width'><title>" + title.replace("<", "&lt;") +
                "</title><style>html,body,#app{margin:0;width:100%;height:100%;overflow:hidden;background:#050b14;color:#fff}#app{position:relative}.item{position:absolute;overflow:hidden;display:flex;align-items:center;justify-content:center}img{width:100%;height:100%;object-fit:contain}</style></head>" +
                "<body><div id='app'></div><script>fetch('./project.json').then(r=>r.json()).then(p=>{const d=p.editCanvasConfig||p.detail||{};const a=document.getElementById('app');a.style.width=(d.width||1920)+'px';a.style.height=(d.height||1080)+'px';a.style.background=d.background||d.backgroundColor||'#050b14';(p.componentList||p.component||[]).forEach(c=>{const e=document.createElement('div');e.className='item';const s=c.attr||c.styles||{};e.style.left=(s.x||0)+'px';e.style.top=(s.y||0)+'px';e.style.width=(s.w||s.width||200)+'px';e.style.height=(s.h||s.height||100)+'px';e.textContent=c.option?.title?.text||c.option?.text||c.chartConfig?.title||'';a.appendChild(e)});const k=Math.min(innerWidth/(d.width||1920),innerHeight/(d.height||1080));a.style.transformOrigin='0 0';a.style.transform='scale('+k+')'});</script></body></html>";
    }
}

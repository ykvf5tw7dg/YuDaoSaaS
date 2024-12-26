package cn.iocoder.yudao.module.haoka.api.liantong.model.common;

/**
 * 额外Bean
 *
 * @author yandq
 * @since 2022-03-28
 */
public class AttachedBean {
    /**
     * 额外参数
     */
    private String mediaInfo;

    public AttachedBean() {
    }

    public AttachedBean(String mediaInfo) {
        this.mediaInfo = mediaInfo;
    }

    public String getMediaInfo() {
        return mediaInfo;
    }

    public void setMediaInfo(String mediaInfo) {
        this.mediaInfo = mediaInfo;
    }
}

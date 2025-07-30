package cn.iocoder.yudao.module.system.util.dict;

import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;

/**
 * @author jingliushuishen
 * {@code @datetime} 2025/6/12 13:05
 */
public class DictNoticeKeyUtils {
    /**
     * 企微群机器人通知
     */
    public static final String ROBOT_NOTICE_KEY_QW = "qw_robot_notice_key";
    /**
     * 钉钉群机器人通知
     */
    public static final String ROBOT_NOTICE_KEY_DD = "dd_robot_notice_key";
    public static String getQWNoticeKeyValueByLabel(String label){
       return DictFrameworkUtils.parseDictDataValue(ROBOT_NOTICE_KEY_QW, label);
    }
    public static String getDDNoticeKeyValueByLabel(String label){
        return DictFrameworkUtils.parseDictDataValue(ROBOT_NOTICE_KEY_DD, label);
    }
    public static String getQWNoticeOrderCreated(){
        return getQWNoticeKeyValueByLabel("order_created");
    }
    public static String getDDNoticeOrderCreatedAccessToken(){
        return getDDNoticeKeyValueByLabel("access_token_order_created");
    }
    public static String getDDNoticeOrderCreatedSignSecret(){
        return getDDNoticeKeyValueByLabel("sign_secret");
    }
}

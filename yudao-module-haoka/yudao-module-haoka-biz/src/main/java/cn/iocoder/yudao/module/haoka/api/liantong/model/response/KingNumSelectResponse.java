package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * ZOP选号服务响应类
 *
 * @author yandq
 * @since 2022-04-06
 */
public class KingNumSelectResponse extends ZopResponse {

    private KingNumSelectRspBody body;

    @Data
    @AllArgsConstructor
    public static class Info {
        @Schema(description = "号码，重要")
        private String serialNumber;

        @Schema(description = "预存款，重要，单位：元")
        private String advanceLimit;

        @Schema(description = "靓号详情规则说明下标（对应的是靓号numRetailList里面的下标）")
        private String niceFlag;

        @Schema(description = "月承诺通信费，重要，单位：元")
        private String monthFeeLimit;

        @Schema(description = "1代表号码属于号码组，0代表不属于号码组")
        private String groupFlag;

        @Schema(description = "靓号标志位：0 普号，1 靓号，重要")
        private String niceRule;

        @Schema(description = "合约期，单位：月")
        private String monthLimit;

        @Schema(description = "惠字标（1代表后四位带4,0代表后四位不带4）")
        private String tailNumTag;

        @Schema(description = "（默认为0）0非特色靓号 1爱情号 2吉祥号 3事业号")
        private String featureType;

        @Schema(description = "（默认为0）对应的是featureNameList的第一个，例如：万事如意")
        private String featureNameIndex;

        @Schema(description = "（默认为0）高亮位数，例如：最后三位高亮")
        private String highLightNums;

        @Schema(description = "（默认为0）顶级高亮位数")
        private String topHighLightNums;
        // 将List<String> numArray转换为List<Info>
    }


    public static class KingNumSelectRspBody {

        public static List<Info> convertToInfoList(List<String> numArray) {
            List<Info> infoList = new ArrayList<>();
            int size = numArray.size();
            for (int i = 0; i < size; i += 12) {
                Info info = new Info(
                        numArray.get(i),
                        numArray.get(i + 1),
                        numArray.get(i + 2),
                        numArray.get(i + 3),
                        numArray.get(i + 4),
                        numArray.get(i + 5),
                        numArray.get(i + 6),
                        numArray.get(i + 7),
                        numArray.get(i + 8),
                        numArray.get(i + 9),
                        numArray.get(i + 10),
                        numArray.get(i + 11)
                );
                infoList.add(info);
            }
            return infoList;
        }

        public List<Info> getNumInfoArray() {
            return convertToInfoList(this.numArray);
        }

        /**
         * 根据省份展示惠字标识【后四位带4】如果为1则为展示，0问不展示
         */
        private String provinceShowHuiTag;
        /**
         * 针对numArray数组的切分长度
         */
        private String splitLen;
        /**
         * 逗号分隔，以十二个为单位切割numArray数组
         * 例如：[15699753162, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 18613811561, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0]
         * serialNumber	string	号码，重要
         * advanceLimit	string	预存款，重要，单位：元
         * niceFlag	string	靓号详情规则说明下标（对应的是靓号numRetailList里面的下标）
         * monthFeeLimit	string	月承诺通信费，重要，单位：元
         * groupFlag	string	1代表号码属于号码组，0代表不属于号码组
         * niceRule	string	靓号标志位：0 普号，1 靓号， 重要
         * monthLimit	string	合约期， 单位：月
         * tailNumTag	string	惠字标（1代表后四位带4,0代表后四位不带4）
         * featureType	string	（默认为0） 0非特色靓号 1爱情号 2吉祥号 3.事业号
         * featureNameIndex	string	（默认为0）对应的是featureNameList 的第一个 万事如意
         * highLightNums	string	（默认为0）高亮位数 最后三位高亮
         * topHighLightNums	string	（默认为0） 顶级高亮位数
         */
        private List<String> numArray;

        /**
         * 特色靓号名称列表
         */
        private List<String> featureNameList;
        /**
         * 返还详情列表
         */
        private List<String> numRetailList;
        /**
         * 返还详情
         */
        private String featureName;

        public String getProvinceShowHuiTag() {
            return provinceShowHuiTag;
        }

        public void setProvinceShowHuiTag(String provinceShowHuiTag) {
            this.provinceShowHuiTag = provinceShowHuiTag;
        }

        public String getSplitLen() {
            return splitLen;
        }

        public void setSplitLen(String splitLen) {
            this.splitLen = splitLen;
        }

        public List<String> getNumArray() {
            return numArray;
        }

        public void setNumArray(List<String> numArray) {
            this.numArray = numArray;
        }

        public List<String> getFeatureNameList() {
            return featureNameList;
        }

        public void setFeatureNameList(List<String> featureNameList) {
            this.featureNameList = featureNameList;
        }

        public List<String> getNumRetailList() {
            return numRetailList;
        }

        public void setNumRetailList(List<String> numRetailList) {
            this.numRetailList = numRetailList;
        }

        public String getFeatureName() {
            return featureName;
        }

        public void setFeatureName(String featureName) {
            this.featureName = featureName;
        }
    }

    public KingNumSelectRspBody getBody() {
        return body;
    }

    public void setBody(KingNumSelectRspBody body) {
        this.body = body;
    }
}

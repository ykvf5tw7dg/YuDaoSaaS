package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

import java.util.List;

/**
 * 收货地址省市区和号码省市信息查询接口响应类
 *
 * @author yandq
 * @since 2022-03-28
 */
public class KingPostInfoResponse extends ZopResponse {

    private List<PostInfo> body;

    public List<PostInfo> getBody() {
        return body;
    }

    public void setBody(List<PostInfo> body) {
        this.body = body;
    }

    public static class PostInfo {
        /**
         * 收货地址省份编码 6位长度
         */
        private String postProvinceCode;
        /**
         * 收货地址省份名称
         */
        private String postProvinceName;
        /**
         * 收货地址地市编码 6位长度
         */
        private String postCityCode;
        /**
         * 收货地址地市名称
         */
        private String postCityName;
        /**
         * 收货地址区县编码 6位长度
         */
        private String postDistrictCode;
        /**
         * 收货地址区县名称
         */
        private String postDistrictName;
        /**
         * 号码归属省份编码 2位长度
         */
        private String numProvinceCode;
        /**
         * 号码归属省份名称
         */
        private String numProvinceName;
        /**
         * 号码归属地市编码 3位长度
         */
        private String numCityCode;
        /**
         * 号码归属地市名称
         */
        private String numCityName;

        public String getPostProvinceCode() {
            return postProvinceCode;
        }

        public void setPostProvinceCode(String postProvinceCode) {
            this.postProvinceCode = postProvinceCode;
        }

        public String getPostProvinceName() {
            return postProvinceName;
        }

        public void setPostProvinceName(String postProvinceName) {
            this.postProvinceName = postProvinceName;
        }

        public String getPostCityCode() {
            return postCityCode;
        }

        public void setPostCityCode(String postCityCode) {
            this.postCityCode = postCityCode;
        }

        public String getPostCityName() {
            return postCityName;
        }

        public void setPostCityName(String postCityName) {
            this.postCityName = postCityName;
        }

        public String getPostDistrictCode() {
            return postDistrictCode;
        }

        public void setPostDistrictCode(String postDistrictCode) {
            this.postDistrictCode = postDistrictCode;
        }

        public String getPostDistrictName() {
            return postDistrictName;
        }

        public void setPostDistrictName(String postDistrictName) {
            this.postDistrictName = postDistrictName;
        }

        public String getNumProvinceCode() {
            return numProvinceCode;
        }

        public void setNumProvinceCode(String numProvinceCode) {
            this.numProvinceCode = numProvinceCode;
        }

        public String getNumProvinceName() {
            return numProvinceName;
        }

        public void setNumProvinceName(String numProvinceName) {
            this.numProvinceName = numProvinceName;
        }

        public String getNumCityCode() {
            return numCityCode;
        }

        public void setNumCityCode(String numCityCode) {
            this.numCityCode = numCityCode;
        }

        public String getNumCityName() {
            return numCityName;
        }

        public void setNumCityName(String numCityName) {
            this.numCityName = numCityName;
        }

    }
}

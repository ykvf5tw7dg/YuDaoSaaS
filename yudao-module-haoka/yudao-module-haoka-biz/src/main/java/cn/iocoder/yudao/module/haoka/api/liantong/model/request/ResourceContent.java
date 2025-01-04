package cn.iocoder.yudao.module.haoka.api.liantong.model.request;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;

public   class ResourceContent {
        /**
         * 排序序号，如：图片的顺序 1，2，3，4 用于展示
         */
        @FieldValidate(notNull = true)
        private Integer sort;
        /**
         * 图片base64后的字符串
         */
        @FieldValidate(notNull = true)
        private String content;

        public Integer getSort() {
            return sort;
        }

        public void setSort(Integer sort) {
            this.sort = sort;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
}

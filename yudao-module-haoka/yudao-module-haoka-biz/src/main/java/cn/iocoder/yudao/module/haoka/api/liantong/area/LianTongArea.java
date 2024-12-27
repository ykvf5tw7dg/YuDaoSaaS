package cn.iocoder.yudao.module.haoka.api.liantong.area;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

/**
 * 区域节点，包括国家、省份、城市、地区等信息
 *
 * 数据可见 resources/area.csv 文件
 *
 * @author 芋道源码
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"parent"}) // 参见 https://gitee.com/yudaocode/yudao-cloud-mini/pulls/2 原因
public class LianTongArea {

    /**
     * 编号 - 全球，即根目录
     */
    public static final String ID_GLOBAL = "0";
    /**
     * 编号 - 中国
     */
    public static final String ID_CHINA = "1";

    /**
     * 编号
     */
    private String id;
    /**
     * 名字
     */
    private String name;
    /**
     * 类型
     *
     * 枚举 {@link AreaTypeEnum}
     */
    private Integer type;

    /**
     * 收货地址省份编码
     */
    private String provinceCode;
    /**
     * 收货地址省份名称
     */
    private String provinceName;
    /**
     * 收货地址地市编码
     */
    private String cityCode;
    /**
     * 收货地址地市名称
     */
    private String cityName;
    /**
     * 收货地址区县编码
     */
    private String districtCode;
    /**
     * 收货地址区县名称
     */
    private String districtName;
    /**
     * 对应号码归属省份编码
     */
    private String phoneProvinceCode;
    /**
     * 对应号码归属地市编码
     */
    private String phoneCityCode;

    /**
     * 父节点
     */
    @JsonManagedReference
    private LianTongArea parent;
    /**
     * 子节点
     */
    @JsonBackReference
    private List<LianTongArea> children;

}

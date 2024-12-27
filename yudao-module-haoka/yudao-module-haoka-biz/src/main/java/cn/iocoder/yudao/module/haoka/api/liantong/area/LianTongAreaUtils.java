package cn.iocoder.yudao.module.haoka.api.liantong.area;

import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.text.csv.CsvRow;
import cn.hutool.core.text.csv.CsvUtil;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;

import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.findFirst;

/**
 * 区域工具类
 *
 * @author 芋道源码
 */
@Slf4j
public class LianTongAreaUtils {

    /**
     * 初始化 SEARCHER
     */
    @SuppressWarnings("InstantiationOfUtilityClass")
    private final static LianTongAreaUtils INSTANCE = new LianTongAreaUtils();

    /**
     * Area 内存缓存，提升访问速度
     */
    private static Map<String, LianTongArea> areas;

    public static LianTongArea getLianTongAreaByHaokaAddressCode(String code){
        if (code.length()==6){
            return areas.get(code);
        }
        if (code.length()==4){
            return areas.get(code+"00");
        }
        if (code.length()==2){
            return areas.get(code+"0000");
        }
        return areas.get(code);
    }

    private LianTongAreaUtils() {
        areas = new HashMap<>();

        LianTongArea china = new LianTongArea(LianTongArea.ID_GLOBAL, "中国", 1, null, null, null, null, null, null, null, null, null, new ArrayList<>());
        areas.put(LianTongArea.ID_CHINA, china);


        // 从 csv 中加载数据
        List<CsvRow> rows = CsvUtil.getReader().read(ResourceUtil.getUtf8Reader("api/liantong/收货地址省市区编码20200427.csv")).getRows();
        rows.remove(0); // 删除 header
        for (CsvRow row : rows) {
            LianTongArea area = new LianTongArea(
                    row.get(4), // 区县编码作为ID
                    row.get(5), // 区县名称
                    AreaTypeEnum.DISTRICT.getType(), // 类型为区县
                    row.get(0), // 省份编码
                    row.get(1), // 省份名称
                    row.get(2), // 地市编码
                    row.get(3), // 地市名称
                    row.get(4), // 区县编码
                    row.get(5), // 区县名称
                    row.get(6), // 号码归属省份编码
                    row.get(7), // 号码归属地市编码
                    null, // 父节点
                    new ArrayList<>() // 子节点
            );


            // 处理省
            LianTongArea belongProvince = areas.get(area.getProvinceCode());
            if (belongProvince == null) {
                belongProvince = new LianTongArea(
                        row.get(0), // 省份编码
                        row.get(1), // 省份名称
                        AreaTypeEnum.PROVINCE.getType(), // 类型为区县
                        row.get(0), // 省份编码
                        row.get(1), // 省份名称
                        null, // 地市编码
                        null, // 地市名称
                        null, // 区县编码
                        null, // 区县名称
                        null, // 号码归属省份编码
                        null, // 号码归属地市编码
                        china, // 父节点
                        new ArrayList<>() // 子节点
                );
                china.getChildren().add(belongProvince);
                areas.put(area.getProvinceCode(), belongProvince);
            }


            // 处理市
            Map<String, LianTongArea> cityMap = belongProvince.getChildren().stream().collect(Collectors.toMap(LianTongArea::getId, it -> it));
            LianTongArea belongCity = cityMap.get(area.getCityCode());
            if (belongCity == null) {
                belongCity = new LianTongArea(
                        row.get(2), // 地市编码
                        row.get(3), // 地市名称
                        AreaTypeEnum.CITY.getType(), // 类型为区县
                        row.get(0), // 省份编码
                        row.get(1), // 省份名称
                        row.get(2), // 地市编码
                        row.get(3), // 地市名称
                        null, // 区县编码
                        null, // 区县名称
                        row.get(6), // 号码归属省份编码
                        row.get(7), // 号码归属地市编码
                        belongProvince, // 父节点
                        new ArrayList<>() // 子节点
                );
                belongProvince.getChildren().add(belongCity);
                areas.put(belongCity.getId(), belongCity);
            }
            // 处理县 创建 Area 对象 县
            Map<String, LianTongArea> areaAreaMap = belongCity.getChildren().stream().collect(Collectors.toMap(LianTongArea::getId, it -> it));
            LianTongArea areaInfo = cityMap.get(area.getId());
            if (areaInfo == null) {
                areaInfo = new LianTongArea(
                        row.get(4), // 区县编码作为ID
                        row.get(5), // 区县名称
                        AreaTypeEnum.DISTRICT.getType(), // 类型为区县
                        row.get(0), // 省份编码
                        row.get(1), // 省份名称
                        row.get(2), // 地市编码
                        row.get(3), // 地市名称
                        row.get(4), // 区县编码
                        row.get(5), // 区县名称
                        row.get(6), // 号码归属省份编码
                        row.get(7), // 号码归属地市编码
                        belongCity, // 父节点
                        new ArrayList<>() // 子节点
                );
                belongCity.getChildren().add(areaInfo);
                areas.put(areaInfo.getId(), areaInfo);
            }
        }
    }

    /**
     * 获得指定编号对应的区域
     *
     * @param id 区域编号
     * @return 区域
     */
    public static LianTongArea getArea(String id) {
        return areas.get(id);
    }

    /**
     * 获得指定区域对应的编号
     *
     * @param pathStr 区域路径，例如说：河南省/石家庄市/新华区
     * @return 区域
     */
    public static LianTongArea parseArea(String pathStr) {
        String[] paths = pathStr.split("/");
        LianTongArea area = null;
        for (String path : paths) {
            if (area == null) {
                area = findFirst(areas.values(), item -> item.getName().equals(path));
            } else {
                area = findFirst(area.getChildren(), item -> item.getName().equals(path));
            }
        }
        return area;
    }

    /**
     * 获取所有节点的全路径名称如：河南省/石家庄市/新华区
     *
     * @param areas 地区树
     * @return 所有节点的全路径名称
     */
    public static List<String> getAreaNodePathList(List<LianTongArea> areas) {
        List<String> paths = new ArrayList<>();
        areas.forEach(area -> getAreaNodePathList(area, "", paths));
        return paths;
    }

    /**
     * 构建一棵树的所有节点的全路径名称，并将其存储为 "祖先/父级/子级" 的形式
     *
     * @param node  父节点
     * @param path  全路径名称
     * @param paths 全路径名称列表，省份/城市/地区
     */
    private static void getAreaNodePathList(LianTongArea node, String path, List<String> paths) {
        if (node == null) {
            return;
        }
        // 构建当前节点的路径
        String currentPath = path.isEmpty() ? node.getName() : path + "/" + node.getName();
        paths.add(currentPath);
        // 递归遍历子节点
        for (LianTongArea child : node.getChildren()) {
            getAreaNodePathList(child, currentPath, paths);
        }
    }

    /**
     * 格式化区域
     *
     * @param id 区域编号
     * @return 格式化后的区域
     */
    public static String format(String id) {
        return format(id, " ");
    }

    /**
     * 格式化区域
     * <p>
     * 例如说：
     * 1. id = “静安区”时：上海 上海市 静安区
     * 2. id = “上海市”时：上海 上海市
     * 3. id = “上海”时：上海
     * 4. id = “美国”时：美国
     * 当区域在中国时，默认不显示中国
     *
     * @param id        区域编号
     * @param separator 分隔符
     * @return 格式化后的区域
     */
    public static String format(String id, String separator) {
        // 获得区域
        LianTongArea area = areas.get(id);
        if (area == null) {
            return null;
        }

        // 格式化
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < AreaTypeEnum.values().length; i++) { // 避免死循环
            sb.insert(0, area.getName());
            // “递归”父节点
            area = area.getParent();
            if (area == null
                    || ObjectUtils.equalsAny(area.getId(), LianTongArea.ID_GLOBAL, LianTongArea.ID_CHINA)) { // 跳过父节点为中国的情况
                break;
            }
            sb.insert(0, separator);
        }
        return sb.toString();
    }

    /**
     * 获取指定类型的区域列表
     *
     * @param type 区域类型
     * @param func 转换函数
     * @param <T>  结果类型
     * @return 区域列表
     */
    public static <T> List<T> getByType(AreaTypeEnum type, Function<LianTongArea, T> func) {
        return convertList(areas.values(), func, area -> type.getType().equals(area.getType()));
    }

    /**
     * 根据区域编号、上级区域类型，获取上级区域编号
     *
     * @param id   区域编号
     * @param type 区域类型
     * @return 上级区域编号
     */
    public static String getParentIdByType(String id, @NonNull AreaTypeEnum type) {
        for (int i = 0; i < Byte.MAX_VALUE; i++) {
            LianTongArea area = LianTongAreaUtils.getArea(id);
            if (area == null) {
                return null;
            }
            // 情况一：匹配到，返回它
            if (type.getType().equals(area.getType())) {
                return area.getId();
            }
            // 情况二：找到根节点，返回空
            if (area.getParent() == null || area.getParent().getId() == null) {
                return null;
            }
            // 其它：继续向上查找
            id = area.getParent().getId();
        }
        return null;
    }

}

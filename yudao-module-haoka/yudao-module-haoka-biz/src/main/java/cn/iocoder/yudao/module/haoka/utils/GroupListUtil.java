package cn.iocoder.yudao.module.haoka.utils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author xiongxiong
 * @description: 数组分片工具
 * @date 2024/12/30
 */
public class GroupListUtil {
    public static <T> List<List<T>> groupList(List<T> originalList, int groupSize) {
        if (groupSize <= 0) {
            throw new IllegalArgumentException("Group size must be positive.");
        }
        List<List<T>> result = new ArrayList<>();
        int size = originalList.size();
        for (int i = 0; i < size; i += groupSize) {
            int endIndex = i + groupSize;
            if (endIndex > size) {
                endIndex = size;
            }
            List<T> sub = new ArrayList<>(originalList.subList(i, endIndex));
            result.add(sub);
        }
        return result;
    }
}

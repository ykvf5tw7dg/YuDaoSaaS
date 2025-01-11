package cn.iocoder.yudao.module.haoka.utils;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class IdCardAgeCalculator {

    /**
     * 根据身份证号码计算年龄
     *
     * @param idCard 身份证号码
     * @return 年龄
     * @throws IllegalArgumentException 如果身份证号码无效
     */
    public static int calculateAge(String idCard) {
        // 校验身份证号码长度
        if (idCard == null || (idCard.length() != 15 && idCard.length() != 18)) {
            throw new IllegalArgumentException("无效的身份证号码");
        }

        // 提取出生日期部分
        String birthDateStr;
        if (idCard.length() == 15) {
            // 15位身份证：7-12位是出生日期（YYMMDD）
            birthDateStr = "19" + idCard.substring(6, 12);
        } else {
            // 18位身份证：7-14位是出生日期（YYYYMMDD）
            birthDateStr = idCard.substring(6, 14);
        }

        // 解析出生日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate birthDate = LocalDate.parse(birthDateStr, formatter);

        // 获取当前日期
        LocalDate currentDate = LocalDate.now();

        // 计算年龄
        return Period.between(birthDate, currentDate).getYears();
    }
}
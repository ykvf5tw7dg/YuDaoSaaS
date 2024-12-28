package cn.iocoder.yudao.module.haoka.api.hunandianxin;

/**
 * 湖南省区域信息---配置
 *
 * @author lixiangjiang
 * @Description:
 * @date 2018年7月31日
 */
public enum HNLanCode {
    yueyang("730", "岳阳", "4306", "2", "730", "10", "1660", "8430600", "4306022027637", "HNWT00730"),
    changsha("731", "长沙", "4301", "1350", "731", "11", "1650", "8430100", "4301022027773", "HNWT00731"),
    zhuzhou("732", "湘潭", "4303", "21", "731", "12", "1657", "8430300", "4303022035377", "HNWT00732"),
    xiangtan("733", "株洲", "4302", "27", "731", "13", "1648", "8430200", "4302032027789", "HNWT00733"),
    hengyang("734", "衡阳", "4304", "34", "734", "14", "1652", "8430400", "4304072027807", "HNWT00734"),
    chenzhou("735", "郴州", "4310", "44", "735", "15", "1651", "8431000", "4310032027827", "HNWT00735"),
    changde("736", "常德", "4307", "56", "736", "16", "1649", "8430700", "4307022027839", "HNWT00736"),
    yiyang("737", "益阳", "4309", "66", "737", "17", "1658", "8430900", "4309032027883", "HNWT00737"),
    loudi("738", "娄底", "4313", "73", "738", "18", "1655", "8431300", "4313022027891", "HNWT00738"),
    shaoyang("739", "邵阳", "4305", "80", "739", "19", "1656", "8430500", "4305032028025", "HNWT00739"),
    xiangxi("743", "湘西", "4331", "92", "743", "20", "1654", "8433100", "4331012028044", "HNWT00743"),
    zhangjiajie("744", "张家界", "4308", "102", "744", "21", "1661", "8430800", "4308022028055", "HNWT00744"),
    huaihua("745", "怀化", "4312", "108", "745", "22", "1653", "8431200", "4312022028175", "HNWT00745"),
    yongzhou("746", "永州", "4311", "122", "746", "23", "1659", "8431100", "4311032028119", "HNWT00746");


    private final String code;  //编码
    private final String name; //名称
    private final String idCard4; //身份正前4位
    private final String crmId; //crm对区域的描述
    private final String queryLanCode;//查询区域
    private final String yxId;//营协系统ID
    private final String staffNo;//staffNo 订购时的参数
    private final String consistencyLanId;//渠道一致性二期，接口入参对应地市ID
    private final String channel_nbr;  //渠道帐号
    private final String staffCode; //工号

    private HNLanCode(String code, String name,
                      String idCard4,
                      String crmId,
                      String queryLanCode,
                      String yxId,
                      String staffNo,
                      String consistencyLanId,
                      String channel_nbr,
                      String staffCode) {
        this.code = code;
        this.name = name;
        this.idCard4 = idCard4;
        this.crmId = crmId;
        this.queryLanCode = queryLanCode;
        this.yxId = yxId;
        this.staffNo = staffNo;
        this.consistencyLanId = consistencyLanId;
        this.channel_nbr = channel_nbr;
        this.staffCode = staffCode;

    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getIdCard4() {
        return idCard4;
    }

    public String getCrmId() {
        return crmId;
    }

    public String getQueryLanCode() {
        return queryLanCode;
    }

    public String getYxId() {
        return yxId;
    }

    public String getConsistencyLanId() {
        return consistencyLanId;
    }

    public String getStaffNo() {
        return staffNo;
    }

    public String getChannel_nbr() {
        return channel_nbr;
    }

    public String getStaffCode() {
        return staffCode;
    }

    public String toString() {
        return this.getCode();
    }

    /**
     * 根据名称获取区域id
     *
     * @param lanName
     * @return
     */
    public static String getLanCodeByName(String lanName) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getName().equals(lanName)) {
                return lancode.getCode();
            }
        }
        return null;
    }

    /**
     * 根据身份正前4位获取区域id
     *
     * @param idCard4
     * @return
     */
    public static String getLanCodeByIdCard4(String idCard4) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getIdCard4().equals(idCard4)) {
                return lancode.getCode();
            }
        }

        return null;
    }

    /**
     * 根据  consistencyLanId;渠道一致性二期，接口入参对应地市ID  获取区域id
     *
     * @param crmId
     * @return
     */
    public static String getLanCodeByCrmId(String crmId) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getCrmId().equals(crmId)) {
                return lancode.getCode();
            }
        }

        return null;
    }

    /**
     * 根据crm区域编码获取区域名称
     *
     * @param crmId
     * @return
     */
    public static String getLanNameByCrmId(String crmId) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getConsistencyLanId().equals(crmId)) {
                return lancode.getName();
            }
        }

        return null;
    }

    public static HNLanCode getHNLanCodeByLanCode(String lanCode) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getCode().equals(lanCode)) {
                return lancode;
            }
        }

        return null;
    }

    /**
     * 是否包含区号
     *
     * @param lanCode
     * @return
     */
    public static boolean hasLanCode(String lanCode) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getCode().equals(lanCode)) {
                return true;
            }
        }

        return false;
    }

    /**
     * 根据查询的区域，获取需要查询的区域列表
     *
     * @param queryLanCode
     * @return
     */
    public static String[] getLanCodesByQueryType(String queryLanCode) {
        String[] lans = new String[14];
        int i = 0;
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getQueryLanCode().equals(queryLanCode)) {
                lans[i] = lancode.getCode();
                i++;
            }
        }

        if (i == 0) {
            return new String[]{queryLanCode};
        }

        String[] returnLans = new String[i + 1];
        for (int j = 0; i < returnLans.length; j++) {
            returnLans[j] = lans[j];
        }
        return returnLans;
    }

    /**
     * 获取湖南省所有的地市区域ID
     *
     * @return
     */
    public static String[] getCodes() {
        HNLanCode[] codes = HNLanCode.values();
        String[] lans = new String[codes.length];
        int i = 0;
        for (HNLanCode lancode : HNLanCode.values()) {
            lans[i] = lancode.getCode();
            i++;
        }
        return lans;
    }

    /**
     * 渠道一致性二期
     *
     * @throws
     * @Title: getConsistencyLanIdByCode 能力平台
     * @Description: 根据地市ID获取接口对应的入参地市编码
     * @author hjs
     * @date 2019年1月22日
     * @param: @param code
     * @param: @return
     * @return: String
     */
    public static String getConsistencyLanIdByCode(String code) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getCode().equals(code)) {
                return lancode.getConsistencyLanId();
            }
        }
        return null;
    }

    /**
     * 渠道一致性二期
     *
     * @throws
     * @Title: getStaffNoByCode 能力平台
     * @Description: 根据地市ID获取接口对应的入参工号ID
     * @author hjs
     * @date 2019年2月18日
     * @param: @param code
     * @param: @return
     * @return: String
     */
    public static String getStaffNoByCode(String code) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getCode().equals(code)) {
                return lancode.getStaffNo();
            }
        }
        return null;
    }

    public static String getChannelNbrByCode(String code) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getCode().equals(code)) {
                return lancode.getChannel_nbr();
            }
        }
        return null;
    }

    public static String getStaffCodeByCode(String code) {
        for (HNLanCode lancode : HNLanCode.values()) {
            if (lancode.getCode().equals(code)) {
                return lancode.getStaffCode();
            }
        }
        return null;
    }
}

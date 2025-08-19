package com.ruoyi.mes.common.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.utils.CacheUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.http.HttpUtils;
import com.ruoyi.framework.web.service.ConfigService;
import com.ruoyi.mes.common.service.AsyncSendData;
import com.ruoyi.mes.equlog.domain.MesCollectTaskLog;
import com.ruoyi.mes.equlog.service.IMesCollectTaskLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.ConnectionCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.bind.annotation.*;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;


@RestController
@EnableAsync
@Slf4j
@RequestMapping("/mes/api")
public class MesRest {
    @Autowired
    private ConfigService configService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${mes.collector.startTime}")
    private String startTime;

    @Value("${mes.collector.endTime}")
    private String endTime;

    @Autowired
    private AsyncSendData asyncSendData;

    /**
     * 数采接口
     * @param jsonObjectList
     * @return
     */
    @ResponseBody
    @PostMapping("/reception")
    public List<Map<String,Object>> reception(@RequestBody List<JSONObject> jsonObjectList){
        List<Map<String,Object>> mapList=new ArrayList<>();
        String enabled=configService.getKey("system.collector.enabled");
        if(StringUtils.isEmpty(enabled)||"false".equals(enabled)){
            return  mapList;
        }
        if(jsonObjectList==null) {
            Map<String,Object> map=new HashMap<>();
            map.put("macNo",null);
            map.put("code",400);
            mapList.add(map);
        }else{
            Date nowDate= DateUtils.getNowDate();
            //System.out.println(payLoad.getPayload());
            int sHour = 8;
            int sMinute = 0;
            if(startTime.indexOf(".")>0) {
                sHour = Integer.parseInt(startTime.split("\\.")[0]);
                sMinute = Integer.parseInt(startTime.split("\\.")[1]);
            }
            Date sTime=DateUtils.setHours(nowDate,sHour);
            sTime=DateUtils.setMinutes(sTime,sMinute);
            sTime=DateUtils.setSeconds(sTime,0);
            sTime=DateUtils.setMilliseconds(sTime,0);

            int eHour = 18;
            int eMinute = 0;
            if(endTime.indexOf(".")>0) {
                eHour = Integer.parseInt(endTime.split("\\.")[0]);
                eMinute = Integer.parseInt(endTime.split("\\.")[1]);
            }
            Date eTime=DateUtils.setHours(nowDate,eHour);
            eTime=DateUtils.setMinutes(eTime,eMinute);
            eTime=DateUtils.setSeconds(eTime,0);
            eTime=DateUtils.setMilliseconds(eTime,0);

            long nTime=System.currentTimeMillis();
            if(nTime>=sTime.getTime() && nTime<=eTime.getTime()) {
                if(jsonObjectList.size()>0){
                    log.info("接收数据JSON:{}",jsonObjectList);
                    Map<String, String> mapCode = (Map<String, String>) CacheUtils.get("mes_equ_code");
                    Map<String, JSONArray> mapMesField = (Map<String, JSONArray>) CacheUtils.get("mes_product_field");
                    Map<String, JSONArray> mapMesRule = (Map<String, JSONArray>) CacheUtils.get("mes_product_rule");
                    //Map<String,String> mapCode=new HashMap<>();
                    if (StringUtils.isNull(mapCode)) {
                        mapCode = new HashMap<>();
                        List<Map<String, Object>> listEqu = jdbcTemplate.queryForList("select equ_code,group_name_code from mes_equipment where group_name_code!=''");
                        if (listEqu.size() > 0) {
                            for (Map<String, Object> equ : listEqu) {
                                mapCode.put(equ.get("equ_code").toString(), equ.get("group_name_code").toString());
                            }
                            CacheUtils.put("mes_equ_code", mapCode);
                        }

                        List<Map<String, Object>> listProduct = jdbcTemplate.queryForList("select product_code,config from mes_product where status='0'");
                        if (listProduct.size() > 0) {
                            mapMesField = new HashMap();
                            mapMesRule = new HashMap();
                            for (Map<String, Object> product : listProduct) {
                                String code=product.get("product_code").toString();
                                String config=product.get("config").toString();
                                if(StringUtils.isNotEmpty(code)&&StringUtils.isNotEmpty(config)){
                                    Map<String, JSONArray> jsonConfig=JSON.parseObject(config,Map.class);
                                    mapMesField.put(code,jsonConfig.get("fieldList"));
                                    mapMesRule.put(code,jsonConfig.get("ruleList"));
                                }
                            }
                            CacheUtils.put("mes_product_field", mapMesField);
                            CacheUtils.put("mes_product_rule", mapMesRule);
                        }
                    }

                    JSONObject json=jsonObjectList.get(0);
                    String updateTime=json.getString("updateTime");
                    if(StringUtils.isNotEmpty(updateTime)) {
                        String weekOfYear = weekOfYear(updateTime.substring(0,10)) ;
                        String year=weekOfYear.substring(0,2);
                        if(!existsTable("mes_collect_base_hour_"+year)){
                            createTable("mes_collect_base_hour_"+year);
                        }
                        if(!existsTable("mes_collect_other_hour_"+year)){
                            createTable("mes_collect_other_hour_"+year);
                        }
                        if(!existsTable("mes_collect_base_"+weekOfYear)){
                            createTable("mes_collect_base_"+weekOfYear);
                        }
                        if(!existsTable("mes_collect_other_"+weekOfYear)){
                            createTable("mes_collect_other_"+weekOfYear);
                        }
                        //JS引擎
                        ScriptEngineManager manager = new ScriptEngineManager();
                        ScriptEngine engine = manager.getEngineByName("js");
                        List<Object[]> equObjList=new ArrayList<>();
                        for (JSONObject jsonObject : jsonObjectList) {
                            //System.out.println(jsonObject.toJSONString());
                            Map<String, Object> map = new HashMap<>();
                            String sqlBase = "INSERT INTO %s (mes_code,update_time,work_status,remark) VALUES (?,?,?,?)";
                            Object[] objects = new Object[4];
                            objects[0] = jsonObject.getString("macNo");
                            objects[1] = jsonObject.getString("updateTime");
                            objects[2] = "0";
                            objects[3] = jsonObject.toJSONString();

                            String productCode=mapCode.get(objects[0]);
                            if(StringUtils.isNotEmpty(productCode)) {
                                JSONArray jsonRuleArray=mapMesRule.get(productCode);
                                for(Object o:jsonRuleArray){
                                    JSONObject rule=(JSONObject) o;
                                    String fieldId=rule.getString("fieldId");
                                    engine.put(fieldId, jsonObject.getString(fieldId));
                                    String formulaId=rule.getString("formulaId");
                                    String value=rule.getString("value");
                                    try {
                                        Boolean result = (Boolean) engine.eval(fieldId+formulaId+"'"+value+"'");
                                        if (result) {
                                            objects[2] = rule.getString("status");
                                            break;
                                        }
                                    } catch (ScriptException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                            //System.out.println("设备状态:"+objects[2]);
                            int intM = jdbcTemplate.update(String.format(sqlBase, "mes_collect_base"), objects);
                            if (intM > 0) {
                                List<Map<String, Object>> mapObjList = jdbcTemplate.queryForList("select id from mes_collect_base where mes_code='" + objects[0] + "' and update_time='" + objects[1] + "'");
                                if (mapObjList.size() == 0) {
                                    map.put("code", 400);
                                } else {
                                    Map<String, Object> mapObj = mapObjList.get(0);
                                    Object mesId = mapObj.get("id");

                                    JSONArray jsonFieldArray=mapMesField.get(mapCode.get(objects[0]));
                                    //List<SelectDictData> dictDataList = dictService.getType(mapCode.get(objects[0]));
                                    if(jsonFieldArray!=null&&jsonFieldArray.size()>0) {
                                        String sqlOther = "INSERT INTO %s (mes_code,update_time,field_name,field_value,field_id,mes_id) VALUES (?,?,?,?,?,?)";
                                        List<Object[]> objList = new ArrayList<>();
                                        for (Object dict : jsonFieldArray) {
                                            JSONObject js=(JSONObject) dict;
                                            String key = js.getString("fieldId");
                                            if (jsonObject.containsKey(key)) {
                                                Object[] objectOther = new Object[6];
                                                objectOther[0] = jsonObject.getString("macNo");
                                                objectOther[1] = jsonObject.getString("updateTime");
                                                objectOther[2] = js.getString("fieldName");
                                                objectOther[3] = jsonObject.getString(key);
                                                objectOther[4] = key;
                                                objectOther[5] = mesId;
                                                objList.add(objectOther);
                                            }
                                        }
                                        jdbcTemplate.batchUpdate(String.format(sqlOther, "mes_collect_other"), objList);

                                        Object[] object = new Object[5];
                                        object[0]=objects[0];
                                        object[1]=objects[1];
                                        object[2]=objects[2];
                                        object[3]=objects[3];
                                        object[4]=mesId;
                                        sqlBase = "INSERT INTO %s (mes_code,update_time,work_status,remark,id) VALUES (?,?,?,?,?)";

                                        //下面是添加到年的小时表中程序
                                        //先删后增
                                        try {
                                            jdbcTemplate.update("delete from mes_collect_base_hour_"+year+" where mes_code='"+object[0]+"' and update_time like '"+object[1].toString().substring(0,13)+"%'");
                                            jdbcTemplate.update("delete from mes_collect_other_hour_"+year+" where mes_code='"+object[0]+"' and update_time like '"+object[1].toString().substring(0,13)+"%'");
                                            jdbcTemplate.update(String.format(sqlBase, "mes_collect_base_hour_" + year), object);
                                            jdbcTemplate.batchUpdate(String.format(sqlOther, "mes_collect_other_hour_" + year), objList);
                                        }catch (Exception e){

                                        }
                                        try {
                                            //下面是添加到每年第几周的程序
                                            jdbcTemplate.update(String.format(sqlBase, "mes_collect_base_" + weekOfYear), object);
                                            jdbcTemplate.batchUpdate(String.format(sqlOther, "mes_collect_other_" + weekOfYear), objList);
                                        }catch (Exception e){

                                        }
                                        map.put("code", 200);
                                    }else{
                                        map.put("code", 400);
                                    }
                                }
                            } else {
                                map.put("code", 400);
                            }
                            Object[] objEqu = new Object[2];
                            objEqu[0] = objects[2];
                            objEqu[1] = objects[0];
                            //System.out.println("equ_code:"+objEqu[1]+";status:"+objEqu[0]);
                            equObjList.add(objEqu);
                            map.put("macNo", jsonObject.getString("macNo"));
                            mapList.add(map);
                        }
                        jdbcTemplate.batchUpdate("update mes_equipment set status=? where equ_code=?",equObjList);
                        //以下是转发功能
                        String enabled4forward=configService.getKey("system.collector.forward.enabled");
                        if(StringUtils.isEmpty(enabled4forward)||"false".equals(enabled4forward)){
                        }else{
                            asyncSendData.DCMDetailWith(updateTime,jsonObjectList);
                        }
                    }else{
                        System.out.println("异常：updateTime:为空");
                    }
                }else{
                    System.out.println("异常：接收数据为空");
                }
                System.out.println("-----接收完成-----");
            }
        }
        return mapList;
    }

    @GetMapping("/table")
    public String isExit(){
        try {
            String isTableSql = "SELECT COUNT(*) as count FROM whb";
            Map<String, Object> map = jdbcTemplate.queryForMap(isTableSql);
            return "true";
        }catch (Exception e){
            return "false";
        }
    }
    /**
     * 判断表是否存在
     *
     * @param tableName 表名
     * @return {@link boolean} 结果（true=存在，false=不存在）
     * @author yunnuo
     */
    public boolean existsTable(String tableName) {
        /*
        String isTableSql = String.format("SELECT COUNT(*) as count FROM information_schema.TABLES WHERE " + "table_name = '%s'", tableName);
        Map<String, Object> map = jdbcTemplate.queryForMap(isTableSql);
        return Integer.parseInt(map.get("count").toString()) > 0;
        */
//        try {
////            String isTableSql = "SELECT COUNT(*) as count FROM "+tableName;
////            Map<String, Object> map = jdbcTemplate.queryForMap(isTableSql);
//            DatabaseMetaData metaData = jdbcTemplate.getDataSource().getConnection().getMetaData();
//            return metaData.getTables(null, null, tableName, null).next();
////            return true;
//        }catch (Exception e){
//            return false;
//        }
        boolean tableExists = Boolean.TRUE.equals(jdbcTemplate.execute((ConnectionCallback<Boolean>) connection -> {
            DatabaseMetaData metaData = connection.getMetaData();
            try (ResultSet resultSet = metaData.getTables(null, null, tableName, null)) {
                return resultSet.next();
            }
        }));

        return tableExists;
    }
    public boolean createTable(String tableName){
        try{
            String pl = "CREATE TABLE `%s` (\n" +
                    "  `id` int(11) NOT NULL,\n" +
                    "  `mes_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  `update_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  `work_status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  `remark` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                    "  PRIMARY KEY (`id`),\n" +
                    "  KEY `mes_code` (`mes_code`),\n" +
                    "  KEY `update_time` (`update_time`),\n" +
                    "  KEY `work_status` (`work_status`)\n" +
                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;";
            if(tableName.startsWith("mes_collect_other")) {
                pl = "CREATE TABLE `%s` (\n" +
                        "  `id` int(11) NOT NULL AUTO_INCREMENT,\n" +
                        "  `mes_id` int(11) NOT NULL,\n" +
                        "  `mes_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `update_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `field_id` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `field_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  `field_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL,\n" +
                        "  PRIMARY KEY (`id`),\n" +
                        "  KEY `mes_id` (`mes_id`),\n" +
                        "  KEY `mes_code` (`mes_code`),\n" +
                        "  KEY `update_time` (`update_time`),\n" +
                        "  KEY `field_id` (`field_id`),\n" +
                        "  KEY `field_value` (`field_value`)\n" +
                        ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;";
            }
            pl= String.format(pl, tableName);
            jdbcTemplate.execute(pl);
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    public String weekOfYear(String day){
        Calendar calendar = Calendar.getInstance();
        int weekOfYear = 1;
        if(StringUtils.isNotEmpty(day)){
            //格式化日期
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date parse = null;
            try {
                parse = simpleDateFormat.parse(day);
                //System.out.println("2019-12-31转换后的日期为：" + parse);
                calendar.setTime(parse);
                //System.out.println("2019-12-31所在周属于第" + weekOfYear + "周");
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        //获得当前日期属于今年的第几周
        weekOfYear = calendar.get(Calendar.MONDAY)+1;
        //System.out.println("第几周："+weekOfYear);

        return (calendar.get(Calendar.YEAR)-2000)+String.format("%02d",weekOfYear);
    }

    //获取单位名称
    @GetMapping("/getTitle")
    public String getFullName(){
        //Map<String,Object> jsonObject= JSON.parseObject(statusRule,Map.class);
        String shortName=configService.getKey("sys.company.fullName");
        if(StringUtils.isEmpty(shortName)){
            shortName="江苏世纪云信息技术有限公司";
        }
        return shortName;
    }
    //获取单位名称
    @GetMapping("/getSubTitle")
    public String getShortName(){
        /*
        ScriptEngineManager manager = new ScriptEngineManager();
        ScriptEngine engine = manager.getEngineByName("js");

        Map<String,Object> jsonObject=  JSON.parseObject(statusRule,Map.class);
        if(StringUtils.isNotNull(jsonObject.get("mes_field_mapper03"))){
            Map<String,Object> mapper= (Map<String,Object>) jsonObject.get("mes_field_mapper03");
            if(StringUtils.isNotNull(mapper.get("field"))){
                System.out.println(mapper.get("field").toString());
                Map<String,Object> rule= (Map<String,Object>) mapper.get("rule");
                Set set = rule.keySet();
                for (Object o : set) {
                    engine.put("s", "0");
                    try {
                        Boolean result = (Boolean) engine.eval(rule.get(o).toString());
                        System.out.println("结果类型:" + result.getClass().getName() + ",计算结果:" + result);
                        if(result){
                            break;
                        }
                    } catch (ScriptException e) {
                        e.printStackTrace();
                    }
                    System.out.println(o+":"+rule.get(o));
                }
            }
        }*/
        String shortName=configService.getKey("sys.company.shortName");
        if(StringUtils.isEmpty(shortName)){
            shortName="世纪云";
        }
        return shortName;
    }
    public static void main(String[] args) {
        Date nowDate= DateUtils.getNowDate();
        System.out.println(DateUtils.getDate().substring(0,10));
        System.out.println(String.format("%02d",11));
        //DateUtils.addDays(nowDate,-2);
        Calendar calendar = Calendar.getInstance();
        // 获取当前年
        int year = calendar.get(Calendar.YEAR);
        // 获取当前月
        int month = calendar.get(Calendar.MONTH) + 1;
        System.out.println(year+"-"+month);
        //DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD,nowDate);
        System.out.println(DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD,DateUtils.addDays(nowDate,-1)));
        System.out.println(DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD,DateUtils.addDays(nowDate,-2)));

        try {
            //用 getLocalHost() 方法创建的InetAddress的对象
            InetAddress address = InetAddress.getLocalHost();
            //System.out.println(address.getHostName());//主机名
            //System.out.println(address.getCanonicalHostName());//主机别名
            System.out.println(address.getHostAddress());//获取IP地址
            System.out.println("===============");
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }

    }
    @GetMapping("/getPowerLink")
    public String getPowerLink(){
        String iframe=configService.getKey("sys.iframe.power");
        String result;
        if(StringUtils.isEmpty(iframe)){
            iframe="";
        }else{
            result=HttpUtils.sendGet(iframe);
            if(StringUtils.isEmpty(result)){
                iframe="";
            }
        }
        return iframe;
    }
    /*
    @GetMapping("/get")
    public void getName(){
        System.setProperty("webdriver.chrome.driver","D:\\docker\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--allowed-ips");
        options.addArguments("--disable-gpu");
        options.addArguments("--ignore-certificate-errors");
        options.setHeadless(false);
        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        //driver.get("https://www.baidu.com");
        driver.get("http://127.0.0.1:86");
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.findElement(By.cssSelector("[name='username']")).clear();
        driver.findElement(By.cssSelector("[name='username']")).sendKeys("admin");
        driver.findElement(By.cssSelector("[name='password']")).clear();
        driver.findElement(By.cssSelector("[name='password']")).sendKeys("admin123");
        driver.findElement(By.id("loginUser")).click();
        // wait of 5 seconds
        //driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(driver.getTitle());
        driver.quit();
    }

    @GetMapping("/put")
    public void put(){
        System.setProperty("webdriver.gecko.driver","D:\\docker\\5-7\\geckodriver.exe");
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--allowed-ips");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--ignore-certificate-errors");
        options.setHeadless(true);
        FirefoxDriver driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        driver.get("http://127.0.0.1:86");
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.findElement(By.cssSelector("[name='username']")).clear();
        driver.findElement(By.cssSelector("[name='username']")).sendKeys("admin");
        driver.findElement(By.cssSelector("[name='password']")).clear();
        driver.findElement(By.cssSelector("[name='password']")).sendKeys("admin123");
        driver.findElement(By.id("loginUser")).click();
        // wait of 5 seconds
        //driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //devTools.createSession();
        //devTools.send(Network.enable(java.util.Optional.empty(),java.util.Optional.empty(), java.util.Optional.empty()));

        System.out.println(driver.getTitle());
        driver.quit();
    }
    @GetMapping("/getDev")
    public void getDev(){
        System.setProperty("webdriver.chrome.driver","D:\\docker\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--allowed-ips");
        options.addArguments("--disable-gpu");
        options.addArguments("--ignore-certificate-errors");
        options.setHeadless(false);
        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("http://127.0.0.1:86");
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        //devTools = driver.getDevTools();
        //devTools.createSession();
        //devTools.send(Network.enable(java.util.Optional.empty(),java.util.Optional.empty(), java.util.Optional.empty()));

        Object response = ((JavascriptExecutor) driver).executeAsyncScript(
         "var callback = arguments[arguments.length - 1];" +
            "var xhr = new XMLHttpRequest(); " +
            //"xhr.timeout = 2000;" +
            "xhr.responseType = \"text\";" +
            "xhr.open('POST', 'http://127.0.0.1:86/mes/api/reception', true);" +
            "xhr.setRequestHeader('Content-type', 'application/json;charset=utf-8');" +
            "xhr.onreadystatechange = function() {" +
            "  if (xhr.readyState == 4) {" +
            "    callback(xhr.responseText);" +
            "  }" +
            "};" +
            "xhr.send('{\"account\":1231,\"startTime\":5654}')"
        );
        //"xhr.send("{fds:'fdsfds'}");
        System.out.println("----------");
        System.out.println(response);
        //String source = driver.getPageSource();

        //driver.get("https://www.baidu.com");

        System.out.println(driver.getTitle());
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.quit();
    }
    @GetMapping("/getHTTP")
    public void getHTTP() throws MalformedURLException, IOException {
        System.setProperty("webdriver.chrome.driver","D:\\docker\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        //driver.get("http://127.0.0.1:86/mes/api/reception");
        driver.get("http://127.0.0.1:86");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.findElement(By.cssSelector("[name='username']")).clear();
        driver.findElement(By.cssSelector("[name='username']")).sendKeys("admin");
        driver.findElement(By.cssSelector("[name='password']")).clear();
        driver.findElement(By.cssSelector("[name='password']")).sendKeys("admin123");
        driver.findElement(By.id("loginUser")).click();
        // wait of 5 seconds
        //driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // establish and open connection with URL
        HttpURLConnection connection= (HttpURLConnection)new URL("http://127.0.0.1:86/mes/equ/list").openConnection();
        // 设置请求方式
        connection.setRequestMethod("POST");
        // 设置是否向HttpURLConnection输出
        connection.setDoOutput(true);
        // 设置是否从httpUrlConnection读入
        connection.setDoInput(true);
        // 设置是否使用缓存
        connection.setUseCaches(false);
        //设置参数类型是json格式
        connection.setRequestProperty("Content-Type", "application/json;charset=utf-8");
        connection.connect();

        String body = "{\"papge\":1,\"limit\":10}";
        //String body = requestString;

        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(connection.getOutputStream(), "UTF-8"));
        writer.write(body);
        writer.close();

        int responseCode = connection.getResponseCode();
        if(responseCode == HttpURLConnection.HTTP_OK) {
            //定义 BufferedReader输入流来读取URL的响应
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
                //result += line;
            }
        }
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.close();
    }
    */

    @Autowired
    private IMesCollectTaskLogService mesCollectTaskLogService;
    @ResponseBody
    @PostMapping("/produceinfo")
    public List<Map<String,Object>> produceinfo(@RequestBody List<MesCollectTaskLog> listMesCollectTaskLog){
        List<Map<String,Object>> mapList=new ArrayList<>();
        if(listMesCollectTaskLog.size()>0){
            for (MesCollectTaskLog log:listMesCollectTaskLog){
                Map<String,Object> map=new HashMap<>();
                map.put("macNo",log.getMacNo());
                map.put("code",200);
                if(mesCollectTaskLogService.insertMesCollectTaskLog(log)>0){
                }else{
                    map.put("code",400);
                }
                mapList.add(map);
            }
        }
        return mapList;
    }
}

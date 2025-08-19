package com.ruoyi.mes.common.rest;


import cn.hutool.core.io.resource.ClassPathResource;
import com.ruoyi.common.utils.StringUtils;
import net.dongliu.apk.parser.ApkFile;
import net.dongliu.apk.parser.bean.ApkMeta;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

@RestController
@RequestMapping("/rest/apk")
public class ApkRest {

    //  文件名称
    private static String name = "";
    //  apk的绝对地址
    private static String apk = "E:\\com.tencent.android.qqdownloader.apk";
    //  拷贝图标的存放位置
    private static String fileName = "E:\\" + name + ".png";

    private static String apkPath = "D:\\APK";


    /*public static void main(String[] args) {

        try {
            *//*File file = new File(apk);

            if (file.exists() && file.isFile()) {
                ApkFile apkFile = new ApkFile(file);
                ApkMeta apkMeta = apkFile.getApkMeta();

                name = apkMeta.getLabel();

                System.out.println("应用名称   :" + apkMeta.getLabel());
                System.out.println("包名       :" + apkMeta.getPackageName());
                System.out.println("版本号     :" + apkMeta.getVersionName());
                System.out.println("图标       :" + apkMeta.getIcon());
                System.out.println("大小       :" + (double) (file.length() * 100 / 1024 / 1024) / 100 + " MB");

            }*//*
            File folder = new File(apkPath);
            File[] files = folder.listFiles();
            if (files.length > 0){
                Arrays.sort(files, Comparator.comparing(File::getName));
                File newest = files[files.length - 1];
                long lastModifiedTime = newest.lastModified();//获取最新文件的修改时间
                System.out.println(lastModifiedTime);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String formattedTime = sdf.format(new Date(lastModifiedTime));
                System.out.println(formattedTime);
            }
            System.out.println("无文件");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }*/


    @RequestMapping("/selectAllApkInfo")
    @ResponseBody
    public List<Map<String,Object>> selectAllApkInfo(){
        List<Map<String,Object>> list = new ArrayList<>();
        try {
            //File file = new File(apk);
            File folder = new File(apkPath);
            File[] files = folder.listFiles();
            if (files.length > 0){
                for (int i = 0;i<files.length;i++){
                    if (files[i].exists() && files[i].isFile()) {
                        Map<String,Object> map = new HashMap<>();
                        ApkFile apkFile = new ApkFile(files[i]);
                        ApkMeta apkMeta = apkFile.getApkMeta();
                        map.put("applicationName",apkMeta.getLabel());//应用名称
                        map.put("apkName",apkMeta.getPackageName());//包名
                        map.put("version",apkMeta.getVersionName());//版本号
                        map.put("icon",apkMeta.getIcon());//图标
                        map.put("size",(double) (files[i].length() * 100 / 1024 / 1024) / 100 + " MB");//大小
                        map.put("fileName",files[i].getName());
                        long lastModifiedTime = files[i].lastModified();//获取文件的修改时间
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        String formattedTime = sdf.format(new Date(lastModifiedTime));
                        map.put("time",formattedTime);
                        list.add(map);
                    }
                }
            }


            /*if (file.exists() && file.isFile()) {
                ApkFile apkFile = new ApkFile(file);
                ApkMeta apkMeta = apkFile.getApkMeta();

                //  拷贝出的icon文件名 根据需要可以随便改
                //name = apkMeta.getLabel();

                map.put("applicationName",apkMeta.getLabel());//应用名称
                map.put("apkName",apkMeta.getPackageName());//包名
                map.put("version",apkMeta.getVersionName());//版本号
                map.put("icon",apkMeta.getIcon());//图标
                map.put("size",(double) (file.length() * 100 / 1024 / 1024) / 100 + " MB");//大小

                //  System.out.println("全部       :===============================");
                //  System.out.println(apkMeta.toString());

                //  拷贝图标
                //saveBit(apkMeta.getIcon());
            }*/
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    @RequestMapping("/download")
    public ResponseEntity<InputStreamResource> downloadApk(@RequestParam("fileName") String fileName) {
        try {
            // APK文件在D:\apk文件夹下
            File file = new File("D:\\APK\\" + fileName);
            byte[] fileContent = new byte[(int) file.length()];

            try (FileInputStream fis = new FileInputStream(file)) {
                int bytesRead = fis.read(fileContent);
                if (bytesRead != file.length()) {
                    throw new IOException("无法读取该文件");
                }
            }

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName + ".apk");
            headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE); // 或者使用 "application/vnd.android.package-archive"

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentLength(fileContent.length)
                    .body(new InputStreamResource(new ByteArrayInputStream(fileContent)));

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


//    @RequestMapping("/download")
//    public Map<String ,Object> downloadLocal(HttpServletResponse response,@RequestParam(required = false) String fileName) {
//        Map<String ,Object> map = new HashMap<>();
//        // 下载本地文件
//        //fileName = "__UNI__0C933FB__20230918161758.apk"; // 文件的默认保存名exportTemplate\personPostMatching\template.xlsx
//        // 读到流中  talentsManage-be/src/main/resources/exportTemplate/personPostMatching
//        //文件存放地址
//        if (StringUtils.isEmpty(fileName)){
//            map.put("code",501);
//            map.put("msg","文件名为空");
//            return map;
//        }
//        File file = new File("D:\\APK\\" + fileName);
//        if (!file.exists() || !file.isFile()){
//            map.put("code",500);
//            map.put("msg","文件不存在");
//            return map;
//        }
//        //下载文件
//        InputStream inStream = null;
//        try {
//            inStream = new FileInputStream(file);
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//        }
//        // 设置输出的格式
//        response.reset();
//        //response.setContentType("bin");
//        String fileN = null;
//        try {
//            fileN = URLEncoder.encode("世纪云","UTF-8");
//        } catch (UnsupportedEncodingException e) {
//            e.printStackTrace();
//        }
//
//        response.addHeader("Content-Disposition", "attachment; filename=\"" + fileN+".apk" + "\"");
//        // 循环取出流中的数据
//        byte[] b = new byte[100];
//        int len;
//        try {
//            while ((len = inStream.read(b)) > 0)
//                response.getOutputStream().write(b, 0, len);
//            inStream.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }finally {
//            try{
//                inStream.close();
//            }catch (IOException e){
//                e.printStackTrace();
//            }
//        }
//        map.put("code",0);
//        map.put("msg","成功");
//        return map;
//
//    }



    public static void saveBit(String Icon) throws IOException {
        ZipInputStream zin = null;

        try {
            //  访问apk 里面的文件
            ZipFile zf = new ZipFile(apk);
            InputStream in = new BufferedInputStream(new FileInputStream(apk));
            zin = new ZipInputStream(in);
            ZipEntry ze;
            while ((ze = zin.getNextEntry()) != null) {
                if (ze.getName().equals(Icon)) {
                    //  拷贝出图标
                    System.out.println("拷贝开始");
                    InputStream inStream = zf.getInputStream(ze);

                    ByteArrayOutputStream outStream = new ByteArrayOutputStream();
                    //创建一个Buffer字符串
                    byte[] buffer = new byte[1024];
                    //每次读取的字符串长度，如果为-1，代表全部读取完毕
                    int len = 0;
                    //使用一个输入流从buffer里把数据读取出来
                    while ((len = inStream.read(buffer)) != -1) {
                        //用输出流往buffer里写入数据，中间参数代表从哪个位置开始读，len代表读取的长度
                        outStream.write(buffer, 0, len);
                    }
                    //关闭输入流
                    inStream.close();
                    //把outStream里的数据写入内存

                    //得到图片的二进制数据，以二进制封装得到数据，具有通用性
                    byte[] data = outStream.toByteArray();
                    //new一个文件对象用来保存图片，默认保存当前工程根目录
                    File imageFile = new File(fileName);
                    //创建输出流
                    FileOutputStream fileOutStream = new FileOutputStream(imageFile);
                    //写入数据
                    fileOutStream.write(data);
                    System.out.println("拷贝结束");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            zin.closeEntry();
        }
    }


}

package com.ruoyi.mes.common.service;

import org.apache.axis.client.Service;
import org.apache.axis.client.Call;
import org.apache.axis.encoding.XMLType;

import javax.xml.namespace.QName;
import javax.xml.rpc.ParameterMode;
import javax.xml.rpc.ServiceException;

public class AXIS {

    public void getWs(){
        String result = "";
        String url = "http://127.0.0.1/uapws/service/nc65to63projectsysplugin";//这是接口地址，注意去掉.wsdl，否则会报错
        Service service = new Service();
        Call call = null;
        try {
            call = (Call) service.createCall();
            call.setTargetEndpointAddress(url);
            String parametersName = "string";//设置参数名
            call.setOperationName("receiptProject");//设置方法名
            call.addParameter(parametersName, XMLType.XSD_STRING, ParameterMode.IN);//方法参数，1参数名、2参数类型、3.入参
            call.setReturnType(XMLType.XSD_STRING);//返回类型
            String str = "json";
            Object resultObject = call.invoke(new Object[] { str });//调用接口
            result = (String) resultObject;
        } catch (Exception e) {
            e.printStackTrace();
        }

    }




    public void getWebService(){
        String endPoint = "http://xxx/Service";// webservice地址
        String targetNamespace = "http://localhost:88/xxx/services";// 命名空间
        String methodName = "test";// 握手验证接口
        try {
            Service service = new Service();
            Call call = (Call) service.createCall();
            call.setTargetEndpointAddress(endPoint);
            call.setOperation(methodName);// 调用的方法
            call.setOperationName(new QName(targetNamespace, methodName));

            Object[] arr = new Object[2];//所需参数数组  参数个数需要与方法对应
            arr[0] = "11";//第一个参数
            arr[1] = "22";//第二个参数
            Object str = call.invoke(arr); // 调用方法
            System.out.println(str); // 返回
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }


}

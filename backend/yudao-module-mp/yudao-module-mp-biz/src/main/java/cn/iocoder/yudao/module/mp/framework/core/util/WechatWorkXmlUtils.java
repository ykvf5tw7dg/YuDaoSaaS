package cn.iocoder.yudao.module.mp.framework.core.util;

import cn.hutool.core.util.XmlUtil;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.util.HashMap;
import java.util.Map;

/**
 * 企业微信XML消息工具类
 */
public class WechatWorkXmlUtils {

    /**
     * 解析XML消息
     */
    public static Map<String, String> parseXml(String xml) {
        Document doc = XmlUtil.parseXml(xml);
        Element root = doc.getDocumentElement();
        
        Map<String, String> result = new HashMap<>();
        for (int i = 0; i < root.getChildNodes().getLength(); i++) {
            if (root.getChildNodes().item(i) instanceof Element) {
                Element element = (Element) root.getChildNodes().item(i);
                result.put(element.getNodeName(), element.getTextContent());
            }
        }
        return result;
    }

    /**
     * 生成响应XML
     */
    public static String generateResponseXml(String encrypt, String signature, String timestamp, String nonce) {
        return String.format(
                "<xml>\n" +
                "   <Encrypt><![CDATA[%s]]></Encrypt>\n" +
                "   <MsgSignature><![CDATA[%s]]></MsgSignature>\n" +
                "   <TimeStamp>%s</TimeStamp>\n" +
                "   <Nonce><![CDATA[%s]]></Nonce>\n" +
                "</xml>", 
                encrypt, signature, timestamp, nonce);
    }
}

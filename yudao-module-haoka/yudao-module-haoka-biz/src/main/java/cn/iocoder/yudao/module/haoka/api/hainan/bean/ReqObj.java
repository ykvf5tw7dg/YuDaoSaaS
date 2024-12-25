package cn.iocoder.yudao.module.haoka.api.hainan.bean;


/**
 *
 * @author pengqiang
 * @date 2017/9/6
 */
public class ReqObj<T> {
    /**
     * 报文头
     * 放置系统参数
     */
    private ReqHeadBean head;

    /**
     * 报文体
     * 放置业务参数
     */
    private  T  body;



    public ReqHeadBean getHead() {
        return head;
    }

    public void setHead(ReqHeadBean head) {
        this.head = head;
    }

    public   T getBody() {
        return body;
    }
    public <X> X getBody(Class<X> cls) {
        return (X) body;
    }

    public void setBody(T body) {
        this.body = body;
    }


}

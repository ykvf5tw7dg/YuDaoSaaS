package cn.iocoder.yudao.framework.common.exception;

import cn.iocoder.yudao.framework.common.enums.ResultEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 自定义异常
 *
 * @author 范劲松
 * @date 2022/08/06 13:46
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class CustomException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private Integer code = 500;

    private String message;

    public CustomException(String message) {
        this.message = message;
    }

    public CustomException(String message, Integer code) {
        this.message = message;
        this.code = code;
    }

    public CustomException(String message, Throwable e) {
        super(message, e);
        this.message = message;
    }

    /**
     * 业务异常
     *
     * @param resultEnum 异常状态编码
     */
    public CustomException(ResultEnum resultEnum) {
        super(resultEnum.getMsg());
        this.code = resultEnum.getCode();
        this.message = resultEnum.getMsg();
    }

    /**
     * 业务异常
     *
     * @param errorCode 异常状态编码
     */
    public CustomException(ErrorCode errorCode) {
        super(errorCode.getMsg());
        this.code = errorCode.getCode();
        this.message = errorCode.getMsg();
    }

    /**
     * 业务异常
     *
     * @param resultEnum 异常状态编码
     */
    public CustomException(ResultEnum resultEnum, String message) {
        super(resultEnum.getMsg());
        this.code = resultEnum.getCode();
        this.message = message;
    }

    /**
     * 业务异常
     *
     * @param errorCode 异常状态编码
     */
    public CustomException(ErrorCode errorCode, String message) {
        super(errorCode.getMsg());
        this.code = errorCode.getCode();
        this.message = message;
    }

}

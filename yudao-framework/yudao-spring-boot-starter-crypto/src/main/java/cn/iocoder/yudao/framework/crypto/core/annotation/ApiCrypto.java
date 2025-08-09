package cn.iocoder.yudao.framework.crypto.core.annotation;


import cn.iocoder.yudao.framework.crypto.core.enums.Algorithm;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 加解密注解
 *
 * @author baoquan.yang
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiCrypto {

  /**
   * 加密算法
   *
   * @return 加密算法
   */
  Algorithm algorithm() default Algorithm.RSA;

  /**
   * 参数是否解密
   *
   * @return 是否解密
   */
  boolean decrypt() default true;

  /**
   * 响应是否加密
   *
   * @return 是否加密
   */
  boolean encrypt() default true;
}

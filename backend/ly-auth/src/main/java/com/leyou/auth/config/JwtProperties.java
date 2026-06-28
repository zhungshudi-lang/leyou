package com.leyou.auth.config;

import com.leyou.common.auth.RsaUtils;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.security.PrivateKey;
import java.security.PublicKey;

/**
 * 读取jwt参数
 */
@Data
@Component
@ConfigurationProperties(prefix = "ly.jwt")
public class JwtProperties {

    private String priKeyPath;
    private String pubKeyPath;

    //定义私钥对象
    private PrivateKey privateKey;
    private PublicKey publicKey;

    @PostConstruct // 代表初始化方法
    public void initMethod() throws Exception {
        privateKey = RsaUtils.getPrivateKey(priKeyPath);
        publicKey = RsaUtils.getPublicKey(pubKeyPath);
    }

    private CookiePojo cookie = new CookiePojo();

    private AppPojo app = new AppPojo();
    @Data
    public class CookiePojo{
        private Integer expire;//过期时间
        private Integer refreshTime;//刷新时间间隔
        private String cookieName;//cookie名称
        private String cookieDomain;//cookie的作用域
    }
    @Data
    public class AppPojo{
        private Integer expire;//过期时间
    }
}

package com.leyou;

import com.leyou.common.auth.RsaUtils;
import org.junit.Test;

import java.security.PrivateKey;
import java.security.PublicKey;

/**
 *
 */
public class RasTest {
    private String publicKeyPath = "D:\\leyou_projects\\javaee142\\software\\rsa-key\\rsa-key.pub";
    private String privateKeyPath = "D:\\leyou_projects\\javaee142\\software\\rsa-key\\rsa-key";


    /**
     * 产生公钥和私钥
     * @throws Exception
     */
    @Test
    public void testGenKey() throws Exception {
        RsaUtils.generateKey(publicKeyPath,privateKeyPath,"itcast",0);
    }

    /**
     * 获取公钥
     */
    @Test
    public void testGetPublicKey() throws Exception {
        PublicKey publicKey = RsaUtils.getPublicKey(publicKeyPath);
        System.out.println(publicKey);
    }

    /**
     * 获取私钥
     */
    @Test
    public void testGetPrivateKey() throws Exception {
        PrivateKey privateKey = RsaUtils.getPrivateKey(privateKeyPath);
        System.out.println(privateKey);
    }
}

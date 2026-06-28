package com.leyou;

import com.leyou.common.auth.JwtUtils;
import com.leyou.common.auth.RsaUtils;
import com.leyou.common.auth.pojo.Payload;
import com.leyou.common.auth.pojo.UserInfo;
import org.junit.Test;

/**
 *
 */
public class JwtTest {

    private String publicKeyPath = "D:\\leyou_projects\\javaee142\\software\\rsa-key\\rsa-key.pub";
    private String privateKeyPath = "D:\\leyou_projects\\javaee142\\software\\rsa-key\\rsa-key";

    @Test
    public void testGenJwt() throws Exception {
        UserInfo userInfo = new UserInfo();
        userInfo.setId(1L);
        userInfo.setUsername("小苍");
        userInfo.setRole("admin");

        String token = JwtUtils.generateTokenExpireInMinutes(userInfo, RsaUtils.getPrivateKey(privateKeyPath),30);
        System.out.println(token);
    }

    @Test
    public void testValidJwt() throws Exception {
        String token = "eyJhbGciOiJSUzI1NiJ9.eyJ1c2VyIjoie1wiaWRcIjoxLFwidXNlcm5hbWVcIjpcIuWwj-iLjVwiLFwicm9sZVwiOlwiYWRtaW5cIn0iLCJqdGkiOiJaamM1T0RneE4yRXRZMk13WXkwME9ETTNMV0V4TVRBdE0ySTVNMkUyWmpsbFl6VTMiLCJleHAiOjE2MDQ3MjQ5MjZ9.DGng5iZ-dLCg23jU_9IghlaXp_HdME32fZtXjrKD4ztwIdM9upTRRmPkeKB_F6VRm5gM0hwoHkqPKB3IzcQgk9Y6UX9NunM4HvRXcyDSjmGy1TUDnwYDIhv7wdEURpKUWXab9s3RotykffcupdortFsw_lok6svlFru0Dly04t31eaBaU1Pqk_OTyBFF3BBPRb4hScns5WGTx-HuVy9WqYHvV48gRFe5uI3YtR0dD56C5H9IrlNNQ2AD5CNLS_qA-cc40kjR9dkIgJDroQSfBGMi_thhgwQFfN453seXuWisgYxKbhUCD8gpz7-_UuXEJEyd4_xp3UhwpmajNgmuMA";
        Payload<UserInfo> payload = JwtUtils.getInfoFromToken(token, RsaUtils.getPublicKey(publicKeyPath),UserInfo.class);
        System.out.println(payload);
    }
}

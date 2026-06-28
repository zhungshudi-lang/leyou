package com.leyou.search;

import com.leyou.LySearchApplication;
import com.leyou.client.item.ItemClient;
import com.leyou.item.pojo.Sku;
import com.leyou.item.pojo.SpuDetail;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

/**
 * 测试远程接口是否可用
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = LySearchApplication.class)
public class ItemClientTest {
    @Autowired
    private ItemClient itemClient;

    @Test
    public void testfindSkusBySpuId(){
        List<Sku> skus = itemClient.findSkusBySpuId(3L);
        skus.forEach(System.out::println);
    }


    @Test
    public void testfindSpuDetialBySpuId(){
        SpuDetail spuDetail = itemClient.findSpuDetialBySpuId(3L);
        System.out.println(spuDetail);
    }
}

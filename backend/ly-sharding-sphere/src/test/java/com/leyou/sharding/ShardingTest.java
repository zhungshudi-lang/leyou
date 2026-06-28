package com.leyou.sharding;

import com.leyou.ShardingSphereApplication;
import com.leyou.sharding.mapper.OrderMapper;
import com.leyou.sharding.pojo.Order;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;
import java.util.Random;

/**
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = ShardingSphereApplication.class)
public class ShardingTest {
    @Autowired
    private OrderMapper orderMapper;

    @Test
    public void testInsert(){
        Random random = new Random();

        for(int i=1;i<=100;i++){
            Order order = new Order();
            order.setUserId(1L);// 使用工具类获取拦截器传递过来的用户id
            order.setStatus(1); // 订单状态
            order.setSourceType(2); // 订单来源 1:app端，2：pc端，3：微信端
            order.setPostFee(0L);// 邮费：全场包邮
            order.setPaymentType(1);// 支付类型：在线支付
            order.setInvoiceType(0);// 发票类型，0无发票，1普通发票，2电子发票，3增值税发票
            order.setActualFee(1L);//实际支付 = 总金额 - 活动金额 ； 这里为了测试我们写个1分
            order.setTotalFee(Long.valueOf(random.nextInt(1000)+i)); // 总金额

            orderMapper.insert(order);
        }
    }


    @Test
    public void testFindAll(){
        List<Order> orders = orderMapper.selectList(null);
        System.out.println(orders.size());
    }

    @Test
    public void testFindById(){
        Order order = orderMapper.selectById(1327452723343265793L);
        System.out.println(order);
    }
}

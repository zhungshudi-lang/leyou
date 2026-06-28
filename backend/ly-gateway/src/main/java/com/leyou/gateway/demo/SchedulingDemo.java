package com.leyou.gateway.demo;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 定时任务类
 */
@Component
public class SchedulingDemo {

    /**
     * 演示固定频率的任务
     *   fixedRate: 固定频率值，毫秒为单位
     */
    //@Scheduled(fixedRate = 5000 )
    public void rateJob(){
        System.out.println("任务执行了。"+new Date());
    }

    /**
     * cron表达式的任务
     *   注意：SpringTask的cron表达式必须是6位 （年份不能修改的，默认就是所有年份）
     *  cron表达式格式：
     *       秒 分 时 日 月 周
     *   支持常用的符号: * - , /
     */
    //@Scheduled(cron = "0/6 * * * * ?")
    public void cronJob(){
        System.out.println("cron任务执行了。"+new Date());
    }
}

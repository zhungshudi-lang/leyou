package com.leyou.search;

import com.leyou.LySearchApplication;
import com.leyou.service.SearchService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * 测试导入数据到ES是否可用
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = LySearchApplication.class)
public class SearchServiceTest {

    @Autowired
    private SearchService searchService;

    @Test
    public void testImportData(){
        searchService.importData();
    }
}

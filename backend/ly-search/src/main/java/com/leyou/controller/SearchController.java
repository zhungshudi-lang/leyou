package com.leyou.controller;

import com.leyou.common.constants.LyConstants;
import com.leyou.search.dto.GoodsDTO;
import com.leyou.search.dto.SearchRequest;
import com.leyou.search.dto.SearchResult;
import com.leyou.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 搜索控制器
 */
@RestController
public class SearchController {
    @Autowired
    private SearchService searchService;

    /**
     * 商品搜索
     */
    @PostMapping("/page")
    public ResponseEntity<SearchResult<GoodsDTO>> goodsSearch(@RequestBody SearchRequest searchRequest){
        SearchResult<GoodsDTO> searchResult = searchService.goodsSearch(searchRequest);
        return ResponseEntity.ok(searchResult);
    }


    /**
     * 商品列表换页
     */
    @PostMapping("/pageChange")
    public ResponseEntity<List<GoodsDTO>> pageChange(@RequestBody SearchRequest searchRequest){
        List<GoodsDTO> goodsDTOList = searchService.pageChange(searchRequest);
        return ResponseEntity.ok(goodsDTOList);
    }
}

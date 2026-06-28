package com.leyou.item.controller;

import com.leyou.common.pojo.PageResult;
import com.leyou.item.pojo.Brand;
import com.leyou.item.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 品牌Controller
 */
@RestController
public class BrandController {
    @Autowired
    private BrandService brandService;

    /**
     * 品牌分页查询
     *   @RequestParam
     *      defaultValue: 默认值，在值为NULL使用
     *      required： 是否必填 true，必填（没有值报错）， false: 不是必填（没有值就是NULL）
     */
    @GetMapping("/brand/page")
    public ResponseEntity<PageResult<Brand>> brandPageQuery(
            @RequestParam(value="page",defaultValue = "1") Integer page,
            @RequestParam(value="rows",defaultValue = "5") Integer rows,
            @RequestParam(value="key",required = false) String key,
            @RequestParam(value="sortBy",required = false) String sortBy,
            @RequestParam(value="desc",required = false) Boolean desc
    ){
        PageResult<Brand> pageResult = brandService.brandPageQuery(page,rows,key,sortBy,desc);
        return ResponseEntity.ok(pageResult);
    }

    /**
     * 添加品牌
     *   @RequestBody Brand brand: 接收页面的json格式的数据: {"key":value...}
     *   Brand brand: 接收页面的普通参数格式: key=value&key=value
     *
     *  接收多个值的参数： 格式： 72,56,76
     *    1）字符串： String cids      72,56,76         （不需要声明@RequstParam注解）
     *    2）数组： String[] cids     [72,56,76]        （不需要声明@RequstParam注解）
     *    3）集合： List<String> cids    [72,56,76]     （必须声明@RequstParam注解）
     *
     */
    @PostMapping("/brand")
    public ResponseEntity<Void> saveBrand(Brand brand,@RequestParam("cids") List<Long> cids){
        brandService.saveBrand(brand,cids);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * 根据id查询品牌
     */
    @GetMapping("/brand/{id}")
    public ResponseEntity<Brand> findBrandById(@PathVariable("id") Long id){
        Brand brand = brandService.findBrandById(id);
        return ResponseEntity.ok(brand);
    }


    /**
     * 根据分类id查询品牌
     */
    @GetMapping("/brand/of/category")
    public ResponseEntity<List<Brand>> findBrandsByCid(@RequestParam("id") Long id){
        List<Brand> brands = brandService.findBrandsByCid(id);
        return ResponseEntity.ok(brands);
    }

    /**
     * 根据id集合查询品牌集合
     */
    @GetMapping("/brand/list")
    public ResponseEntity<List<Brand>> findBrandsByIds(@RequestParam("ids") List<Long> ids){
        List<Brand> brands = brandService.findBrandsByIds(ids);
        return ResponseEntity.ok(brands);
    }
}

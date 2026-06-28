package com.leyou.item.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.leyou.item.pojo.Brand;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 品牌Mapper
 */
public interface BrandMapper extends BaseMapper<Brand>{
    void saveCategoryAndBrand(@Param("cids") List<Long> cids,@Param("id") Long id);

    @Select("SELECT b.* FROM tb_brand b,tb_category_brand cb WHERE b.id=cb.`brand_id` AND cb.`category_id`=#{id}")
    List<Brand> findBrandsByCid(Long id);
}

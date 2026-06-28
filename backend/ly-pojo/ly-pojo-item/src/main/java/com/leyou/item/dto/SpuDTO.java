package com.leyou.item.dto;

import com.baomidou.mybatisplus.annotation.TableName;
import com.leyou.item.pojo.Sku;
import com.leyou.item.pojo.Spu;
import com.leyou.item.pojo.SpuDetail;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 封装商品展示列表需要的数据
 */
@Data
public class SpuDTO extends Spu{
    private Long id;
    private Long brandId;
    private Long cid1;// 1级类目
    private Long cid2;// 2级类目
    private Long cid3;// 3级类目
    private String name;// 商品名称
    private String subTitle;// 子标题
    private Boolean saleable;// 是否上架
    private Date createTime;// 创建时间
    private Date updateTime;// 最后修改时间

    private String brandName;//品牌名称
    private String categoryName;//分类名称

    private SpuDetail spuDetail;//用于接收页面商品保存数据
    private List<Sku> skus;//用于接收页面商品保存数据


}
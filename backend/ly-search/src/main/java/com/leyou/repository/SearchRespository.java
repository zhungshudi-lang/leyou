package com.leyou.repository;

import com.leyou.search.pojo.Goods;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

/**
 * 搜索的Dao接口
 */
public interface SearchRespository extends ElasticsearchRepository<Goods,Long>{
}

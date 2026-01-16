package com.cl.dao;

import com.cl.entity.PurchaseSuggestionEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;

/**
 * 采购建议
 */
public interface PurchaseSuggestionDao extends BaseMapper<PurchaseSuggestionEntity> {
    
    List<PurchaseSuggestionEntity> selectListView(@Param("ew") Wrapper<PurchaseSuggestionEntity> wrapper);

    List<PurchaseSuggestionEntity> selectListView(Pagination page,@Param("ew") Wrapper<PurchaseSuggestionEntity> wrapper);
    
    PurchaseSuggestionEntity selectView(@Param("ew") Wrapper<PurchaseSuggestionEntity> wrapper);

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<PurchaseSuggestionEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<PurchaseSuggestionEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<PurchaseSuggestionEntity> wrapper);

}

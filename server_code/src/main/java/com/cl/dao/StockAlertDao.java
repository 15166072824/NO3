package com.cl.dao;

import com.cl.entity.StockAlertEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;

/**
 * 库存预警记录
 */
public interface StockAlertDao extends BaseMapper<StockAlertEntity> {
    
    List<StockAlertEntity> selectListView(@Param("ew") Wrapper<StockAlertEntity> wrapper);

    List<StockAlertEntity> selectListView(Pagination page,@Param("ew") Wrapper<StockAlertEntity> wrapper);
    
    StockAlertEntity selectView(@Param("ew") Wrapper<StockAlertEntity> wrapper);

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<StockAlertEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<StockAlertEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<StockAlertEntity> wrapper);

}

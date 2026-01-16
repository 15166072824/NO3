package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.StockAlertEntity;
import java.util.List;
import java.util.Map;

public interface StockAlertService extends IService<StockAlertEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
    List<StockAlertEntity> selectListView(Wrapper<StockAlertEntity> wrapper);
    
    StockAlertEntity selectView(Wrapper<StockAlertEntity> wrapper);
    
    PageUtils queryPage(Map<String, Object> params,Wrapper<StockAlertEntity> wrapper);
    
    
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<StockAlertEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<StockAlertEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<StockAlertEntity> wrapper);

}

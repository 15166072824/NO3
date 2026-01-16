package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.PurchaseSuggestionEntity;
import java.util.List;
import java.util.Map;

public interface PurchaseSuggestionService extends IService<PurchaseSuggestionEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
    List<PurchaseSuggestionEntity> selectListView(Wrapper<PurchaseSuggestionEntity> wrapper);
    
    PurchaseSuggestionEntity selectView(Wrapper<PurchaseSuggestionEntity> wrapper);
    
    PageUtils queryPage(Map<String, Object> params,Wrapper<PurchaseSuggestionEntity> wrapper);
    
    
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<PurchaseSuggestionEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<PurchaseSuggestionEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<PurchaseSuggestionEntity> wrapper);

}

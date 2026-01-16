package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YaopinxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YaopinxinxiView;


/**
 * 药品信息
 * 
 * @author 
 * @email 
 * @date 2025-03-27 15:44:15
 */
public interface YaopinxinxiService extends IService<YaopinxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
	List<YaopinxinxiView> selectListView(Wrapper<YaopinxinxiEntity> wrapper);
    
	YaopinxinxiView selectView(@Param("ew") Wrapper<YaopinxinxiEntity> wrapper);
    
	PageUtils queryPage(Map<String, Object> params,Wrapper<YaopinxinxiEntity> wrapper);
    
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YaopinxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YaopinxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YaopinxinxiEntity> wrapper);

    /**
     * 获取库存低于阈值的药品列表
     */
    List<YaopinxinxiEntity> getLowStockMedicines();
    
    /**
     * 检查药品库存是否低于阈值
     */
    boolean isLowStock(Long medicineId);
    
    /**
     * 生成采购建议清单
     */
    List<Map<String, Object>> generatePurchaseSuggestion();

}

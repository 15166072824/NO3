package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


import com.cl.dao.YaopinxinxiDao;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.service.YaopinxinxiService;
import com.cl.entity.view.YaopinxinxiView;

@Service("yaopinxinxiService")
public class YaopinxinxiServiceImpl extends ServiceImpl<YaopinxinxiDao, YaopinxinxiEntity> implements YaopinxinxiService {

    /**
     * 获取库存低于阈值的药品列表
     */
    public List<YaopinxinxiEntity> getLowStockMedicines() {
        List<YaopinxinxiEntity> allMedicines = this.selectList(null);
        List<YaopinxinxiEntity> lowStockList = new ArrayList<>();
        
        for (YaopinxinxiEntity medicine : allMedicines) {
            if (medicine.getZuidikucun() != null && medicine.getKucun() != null) {
                if (medicine.getKucun() <= medicine.getZuidikucun()) {
                    lowStockList.add(medicine);
                }
            }
        }
        
        return lowStockList;
    }
    
    /**
     * 检查药品库存是否低于阈值
     */
    public boolean isLowStock(Long medicineId) {
        YaopinxinxiEntity medicine = this.selectById(medicineId);
        if (medicine == null) {
            return false;
        }
        return medicine.getZuidikucun() != null && medicine.getKucun() != null && medicine.getKucun() <= medicine.getZuidikucun();
    }
    
    /**
     * 生成采购建议清单
     * 根据当前库存和最低阈值计算需要采购的数量
     */
    public List<Map<String, Object>> generatePurchaseSuggestion() {
        List<YaopinxinxiEntity> lowStockMedicines = getLowStockMedicines();
        List<Map<String, Object>> suggestions = new ArrayList<>();
        
        for (YaopinxinxiEntity medicine : lowStockMedicines) {
            Map<String, Object> suggestion = new java.util.HashMap<>();
            suggestion.put("id", medicine.getId());
            suggestion.put("yaopinmingcheng", medicine.getYaopinmingcheng());
            suggestion.put("guige", medicine.getGuige());
            suggestion.put("currentStock", medicine.getKucun());
            suggestion.put("minStock", medicine.getZuidikucun());
            
            // 建议采购量 = 最低阈值 * 2 - 当前库存 (确保有足够的安全库存)
            int suggestPurchase = (medicine.getZuidikucun() * 2) - medicine.getKucun();
            suggestion.put("suggestPurchase", Math.max(suggestPurchase, 10)); // 最少采购10个
            suggestion.put("danjia", medicine.getDanjia());
            suggestion.put("totalPrice", medicine.getDanjia() * Math.max(suggestPurchase, 10));
            suggestion.put("suggestDate", new Date());
            
            suggestions.add(suggestion);
        }
        
        return suggestions;
    }

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YaopinxinxiEntity> page = this.selectPage(
                new Query<YaopinxinxiEntity>(params).getPage(),
                new EntityWrapper<YaopinxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YaopinxinxiEntity> wrapper) {
		  Page<YaopinxinxiView> page =new Query<YaopinxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YaopinxinxiView> selectListView(Wrapper<YaopinxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YaopinxinxiView selectView(Wrapper<YaopinxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<YaopinxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<YaopinxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<YaopinxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}

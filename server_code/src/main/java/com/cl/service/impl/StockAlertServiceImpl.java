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

import com.cl.dao.StockAlertDao;
import com.cl.entity.StockAlertEntity;
import com.cl.service.StockAlertService;

@Service("stockAlertService")
public class StockAlertServiceImpl extends ServiceImpl<StockAlertDao, StockAlertEntity> implements StockAlertService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<StockAlertEntity> page = this.selectPage(
                new Query<StockAlertEntity>(params).getPage(),
                new EntityWrapper<StockAlertEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<StockAlertEntity> wrapper) {
		  Page<StockAlertEntity> page =new Query<StockAlertEntity>(params).getPage();
        page.setRecords(baseMapper.selectListView(page,wrapper));
	    PageUtils pageUtil = new PageUtils(page);
	    return pageUtil;
 }
    
	@Override
	public List<StockAlertEntity> selectListView(Wrapper<StockAlertEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public StockAlertEntity selectView(Wrapper<StockAlertEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
    
    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<StockAlertEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<StockAlertEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<StockAlertEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }

}

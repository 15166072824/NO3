package com.cl.controller;

import java.util.*;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.StockAlertEntity;

import com.cl.service.StockAlertService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

@RestController
@RequestMapping("/stockalert")
public class StockAlertController {
    @Autowired
    private StockAlertService stockAlertService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,StockAlertEntity stockAlert,
        HttpServletRequest request){
        EntityWrapper<StockAlertEntity> ew = new EntityWrapper<StockAlertEntity>();
        PageUtils page = stockAlertService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, stockAlert), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,StockAlertEntity stockAlert,
        HttpServletRequest request){
        EntityWrapper<StockAlertEntity> ew = new EntityWrapper<StockAlertEntity>();
        PageUtils page = stockAlertService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, stockAlert), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R list( StockAlertEntity stockAlert){
        EntityWrapper<StockAlertEntity> ew = new EntityWrapper<StockAlertEntity>();
        ew.allEq(MPUtil.allEQMapPre( stockAlert, "stockAlert")); 
        return R.ok().put("data", stockAlertService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(StockAlertEntity stockAlert){
        EntityWrapper< StockAlertEntity> ew = new EntityWrapper< StockAlertEntity>();
        ew.allEq(MPUtil.allEQMapPre( stockAlert, "stockAlert"));
        StockAlertEntity stockAlertView = stockAlertService.selectView(ew);
        return R.ok("查询库存预警成功").put("data", stockAlertView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        StockAlertEntity stockAlert = stockAlertService.selectById(id);
        return R.ok().put("data", stockAlert);
    }

    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        StockAlertEntity stockAlert = stockAlertService.selectById(id);
        return R.ok().put("data", stockAlert);
    }

    @RequestMapping("/save")
    @SysLog("新增库存预警")
    public R save(@RequestBody StockAlertEntity stockAlert, HttpServletRequest request){
        stockAlertService.insert(stockAlert);
        return R.ok();
    }

    @RequestMapping("/update")
    @SysLog("修改库存预警")
    public R update(@RequestBody StockAlertEntity stockAlert, HttpServletRequest request){
        stockAlertService.updateById(stockAlert);
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除库存预警")
    public R delete(@RequestBody Long[] ids){
        stockAlertService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

}

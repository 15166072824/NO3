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

import com.cl.entity.PurchaseSuggestionEntity;

import com.cl.service.PurchaseSuggestionService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

@RestController
@RequestMapping("/purchasesuggestion")
public class PurchaseSuggestionController {
    @Autowired
    private PurchaseSuggestionService purchaseSuggestionService;

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PurchaseSuggestionEntity purchaseSuggestion,
        HttpServletRequest request){
        EntityWrapper<PurchaseSuggestionEntity> ew = new EntityWrapper<PurchaseSuggestionEntity>();
        PageUtils page = purchaseSuggestionService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, purchaseSuggestion), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PurchaseSuggestionEntity purchaseSuggestion,
        HttpServletRequest request){
        EntityWrapper<PurchaseSuggestionEntity> ew = new EntityWrapper<PurchaseSuggestionEntity>();
        PageUtils page = purchaseSuggestionService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, purchaseSuggestion), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R list( PurchaseSuggestionEntity purchaseSuggestion){
        EntityWrapper<PurchaseSuggestionEntity> ew = new EntityWrapper<PurchaseSuggestionEntity>();
        ew.allEq(MPUtil.allEQMapPre( purchaseSuggestion, "purchaseSuggestion")); 
        return R.ok().put("data", purchaseSuggestionService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(PurchaseSuggestionEntity purchaseSuggestion){
        EntityWrapper< PurchaseSuggestionEntity> ew = new EntityWrapper< PurchaseSuggestionEntity>();
        ew.allEq(MPUtil.allEQMapPre( purchaseSuggestion, "purchaseSuggestion"));
        PurchaseSuggestionEntity purchaseSuggestionView = purchaseSuggestionService.selectView(ew);
        return R.ok("查询采购建议成功").put("data", purchaseSuggestionView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PurchaseSuggestionEntity purchaseSuggestion = purchaseSuggestionService.selectById(id);
        return R.ok().put("data", purchaseSuggestion);
    }

    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PurchaseSuggestionEntity purchaseSuggestion = purchaseSuggestionService.selectById(id);
        return R.ok().put("data", purchaseSuggestion);
    }

    @RequestMapping("/save")
    @SysLog("新增采购建议")
    public R save(@RequestBody PurchaseSuggestionEntity purchaseSuggestion, HttpServletRequest request){
        purchaseSuggestionService.insert(purchaseSuggestion);
        return R.ok();
    }

    @RequestMapping("/update")
    @SysLog("修改采购建议")
    public R update(@RequestBody PurchaseSuggestionEntity purchaseSuggestion, HttpServletRequest request){
        purchaseSuggestionService.updateById(purchaseSuggestion);
        return R.ok();
    }

    @RequestMapping("/delete")
    @SysLog("删除采购建议")
    public R delete(@RequestBody Long[] ids){
        purchaseSuggestionService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

}

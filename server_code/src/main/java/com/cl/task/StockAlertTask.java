package com.cl.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cl.service.StockAlertTaskService;

@Component
public class StockAlertTask {

    private static final Logger logger = LoggerFactory.getLogger(StockAlertTask.class);

    @Autowired
    private StockAlertTaskService stockAlertTaskService;

    @Scheduled(cron = "0 0 9 * * ?")
    public void checkStockAlertsDaily() {
        logger.info("开始执行每日库存预警检查任务");
        try {
            stockAlertTaskService.checkStockAndAlert();
            logger.info("每日库存预警检查任务执行完成");
        } catch (Exception e) {
            logger.error("每日库存预警检查任务执行失败", e);
        }
    }

    @Scheduled(cron = "0 0 10 * * MON")
    public void generatePurchaseSuggestionsWeekly() {
        logger.info("开始执行每周采购建议生成任务");
        try {
            stockAlertTaskService.generatePurchaseSuggestions();
            logger.info("每周采购建议生成任务执行完成");
        } catch (Exception e) {
            logger.error("每周采购建议生成任务执行失败", e);
        }
    }

}

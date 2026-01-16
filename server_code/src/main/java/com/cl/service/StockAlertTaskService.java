package com.cl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.entity.YaopinxinxiEntity;
import com.cl.entity.StockAlertEntity;
import com.cl.entity.PurchaseSuggestionEntity;
import com.cl.entity.ChukujiluEntity;
import com.cl.entity.RukujiluEntity;

import java.util.Date;
import java.util.List;

@Service
public class StockAlertTaskService {

    @Autowired
    private YaopinxinxiService yaopinxinxiService;

    @Autowired
    private StockAlertService stockAlertService;

    @Autowired
    private PurchaseSuggestionService purchaseSuggestionService;

    @Autowired
    private ChukujiluService chukujiluService;

    @Autowired
    private RukujiluService rukujiluService;

    @Transactional
    public void checkStockAndAlert() {
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<>();
        ew.ge("lowStockThreshold", 0);
        List<YaopinxinxiEntity> medicines = yaopinxinxiService.selectList(ew);

        for (YaopinxinxiEntity medicine : medicines) {
            if (medicine.getLowStockThreshold() == null || medicine.getKucun() == null) {
                continue;
            }

            if (medicine.getKucun() <= medicine.getLowStockThreshold()) {
                int alertLevel = 1;
                if (medicine.getKucun() <= medicine.getLowStockThreshold() * 0.5) {
                    alertLevel = 2;
                }

                EntityWrapper<StockAlertEntity> alertEw = new EntityWrapper<>();
                alertEw.eq("yaopin_id", medicine.getId());
                alertEw.eq("status", 0);
                List<StockAlertEntity> existingAlerts = stockAlertService.selectList(alertEw);

                if (existingAlerts.isEmpty()) {
                    StockAlertEntity alert = new StockAlertEntity();
                    alert.setYaopinId(medicine.getId());
                    alert.setYaopinmingcheng(medicine.getYaopinmingcheng());
                    alert.setCurrentStock(medicine.getKucun());
                    alert.setLowStockThreshold(medicine.getLowStockThreshold());
                    alert.setAlertLevel(alertLevel);
                    alert.setStatus(0);
                    stockAlertService.insert(alert);
                }
            }
        }
    }

    @Transactional
    public void generatePurchaseSuggestions() {
        EntityWrapper<YaopinxinxiEntity> ew = new EntityWrapper<>();
        ew.le("kucun", "lowStockThreshold");
        List<YaopinxinxiEntity> lowStockMedicines = yaopinxinxiService.selectList(ew);

        for (YaopinxinxiEntity medicine : lowStockMedicines) {
            EntityWrapper<PurchaseSuggestionEntity> suggestEw = new EntityWrapper<>();
            suggestEw.eq("yaopin_id", medicine.getId());
            suggestEw.eq("status", 0);
            List<PurchaseSuggestionEntity> existingSuggestions = purchaseSuggestionService.selectList(suggestEw);

            if (existingSuggestions.isEmpty()) {
                int avgMonthlyUsage = calculateAverageMonthlyUsage(medicine.getId());
                int suggestedQuantity = calculateSuggestedQuantity(medicine, avgMonthlyUsage);
                int urgencyLevel = calculateUrgencyLevel(medicine);
                int estimatedUsageDays = calculateEstimatedUsageDays(medicine, avgMonthlyUsage);
                int lastPurchaseQuantity = getLastPurchaseQuantity(medicine.getId());

                PurchaseSuggestionEntity suggestion = new PurchaseSuggestionEntity();
                suggestion.setYaopinId(medicine.getId());
                suggestion.setYaopinmingcheng(medicine.getYaopinmingcheng());
                suggestion.setSuggestedQuantity(suggestedQuantity);
                suggestion.setUrgencyLevel(urgencyLevel);
                suggestion.setEstimatedUsageDays(estimatedUsageDays);
                suggestion.setLastPurchaseQuantity(lastPurchaseQuantity);
                suggestion.setStatus(0);

                String remark = "基于历史出库数据自动生成的采购建议";
                if (urgencyLevel >= 2) {
                    remark += " - 紧急采购";
                }
                suggestion.setRemark(remark);

                purchaseSuggestionService.insert(suggestion);
            }
        }
    }

    private int calculateAverageMonthlyUsage(Long medicineId) {
        EntityWrapper<ChukujiluEntity> ew = new EntityWrapper<>();
        ew.eq("yaopin_id", medicineId);
        ew.ge("addtime", new Date(System.currentTimeMillis() - 90L * 24 * 60 * 60 * 1000));
        List<ChukujiluEntity> records = chukujiluService.selectList(ew);

        int totalUsage = 0;
        for (ChukujiluEntity record : records) {
            if (record.getShuliang() != null) {
                totalUsage += record.getShuliang();
            }
        }

        return records.size() > 0 ? (totalUsage / 3) : 30;
    }

    private int calculateSuggestedQuantity(YaopinxinxiEntity medicine, int avgMonthlyUsage) {
        int deficit = medicine.getLowStockThreshold() - medicine.getKucun();
        int suggestedQuantity = avgMonthlyUsage + deficit;
        
        if (suggestedQuantity < avgMonthlyUsage * 0.5) {
            suggestedQuantity = avgMonthlyUsage;
        }
        
        return Math.max(suggestedQuantity, 10);
    }

    private int calculateUrgencyLevel(YaopinxinxiEntity medicine) {
        int currentStock = medicine.getKucun();
        int threshold = medicine.getLowStockThreshold();

        if (currentStock <= threshold * 0.3) {
            return 3;
        } else if (currentStock <= threshold * 0.6) {
            return 2;
        } else {
            return 1;
        }
    }

    private int calculateEstimatedUsageDays(YaopinxinxiEntity medicine, int avgMonthlyUsage) {
        if (avgMonthlyUsage <= 0) {
            return 30;
        }
        return (medicine.getKucun() * 30) / avgMonthlyUsage;
    }

    private int getLastPurchaseQuantity(Long medicineId) {
        EntityWrapper<RukujiluEntity> ew = new EntityWrapper<>();
        ew.eq("yaopin_id", medicineId);
        ew.orderBy("addtime", false);
        ew.last("LIMIT 1");
        
        List<RukujiluEntity> records = rukujiluService.selectList(ew);
        if (records != null && !records.isEmpty()) {
            RukujiluEntity lastRecord = records.get(0);
            return lastRecord.getShuliang() != null ? lastRecord.getShuliang() : 0;
        }
        return 0;
    }

}

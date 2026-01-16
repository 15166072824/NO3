package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 库存预警记录
 */
@TableName("stock_alert")
public class StockAlertEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;

	public StockAlertEntity() {
	}

	public StockAlertEntity(T t) {
		this.yaopinId = (Long) t;
	}

	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;

	/**
	 * 药品ID
	 */
	private Long yaopinId;

	/**
	 * 药品名称
	 */
	private String yaopinmingcheng;

	/**
	 * 当前库存
	 */
	private Integer currentStock;

	/**
	 * 最低库存阈值
	 */
	private Integer lowStockThreshold;

	/**
	 * 预警级别(1:低库存预警, 2:紧急预警)
	 */
	private Integer alertLevel;

	/**
	 * 处理状态(0:未处理, 1:已处理)
	 */
	private Integer status;

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}

	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getYaopinId() {
		return yaopinId;
	}

	public void setYaopinId(Long yaopinId) {
		this.yaopinId = yaopinId;
	}

	public String getYaopinmingcheng() {
		return yaopinmingcheng;
	}

	public void setYaopinmingcheng(String yaopinmingcheng) {
		this.yaopinmingcheng = yaopinmingcheng;
	}

	public Integer getCurrentStock() {
		return currentStock;
	}

	public void setCurrentStock(Integer currentStock) {
		this.currentStock = currentStock;
	}

	public Integer getLowStockThreshold() {
		return lowStockThreshold;
	}

	public void setLowStockThreshold(Integer lowStockThreshold) {
		this.lowStockThreshold = lowStockThreshold;
	}

	public Integer getAlertLevel() {
		return alertLevel;
	}

	public void setAlertLevel(Integer alertLevel) {
		this.alertLevel = alertLevel;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}
}

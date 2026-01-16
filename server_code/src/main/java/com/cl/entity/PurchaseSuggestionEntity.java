package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 采购建议
 */
@TableName("purchase_suggestion")
public class PurchaseSuggestionEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;

	public PurchaseSuggestionEntity() {
	}

	public PurchaseSuggestionEntity(T t) {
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
	 * 建议采购数量
	 */
	private Integer suggestedQuantity;

	/**
	 * 紧急程度(1:一般, 2:紧急, 3:非常紧急)
	 */
	private Integer urgencyLevel;

	/**
	 * 预计使用天数
	 */
	private Integer estimatedUsageDays;

	/**
	 * 上次采购数量
	 */
	private Integer lastPurchaseQuantity;

	/**
	 * 备注
	 */
	private String remark;

	/**
	 * 状态(0:待处理, 1:已采购, 2:已取消)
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

	public Integer getSuggestedQuantity() {
		return suggestedQuantity;
	}

	public void setSuggestedQuantity(Integer suggestedQuantity) {
		this.suggestedQuantity = suggestedQuantity;
	}

	public Integer getUrgencyLevel() {
		return urgencyLevel;
	}

	public void setUrgencyLevel(Integer urgencyLevel) {
		this.urgencyLevel = urgencyLevel;
	}

	public Integer getEstimatedUsageDays() {
		return estimatedUsageDays;
	}

	public void setEstimatedUsageDays(Integer estimatedUsageDays) {
		this.estimatedUsageDays = estimatedUsageDays;
	}

	public Integer getLastPurchaseQuantity() {
		return lastPurchaseQuantity;
	}

	public void setLastPurchaseQuantity(Integer lastPurchaseQuantity) {
		this.lastPurchaseQuantity = lastPurchaseQuantity;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}
}

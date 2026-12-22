package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购预测
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_forecast")
public class SrmForecast extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 预测编号
     */
    private String forecastNo;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 预测期间
     */
    private String forecastPeriod;

    /**
     * 预测数量
     */
    private BigDecimal forecastQty;

    /**
     * 历史均值
     */
    private BigDecimal historyAvgQty;

    /**
     * 置信度
     */
    private BigDecimal confidenceRate;

    /**
     * 预测日期
     */
    private LocalDate forecastDate;

    /**
     * 预测状态
     */
    private Integer forecastStatus;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 责任人ID
     */
    private Long ownerId;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 来源
     */
    private String source;

    /**
     * 版本
     */
    private String version;

    /**
     * 生效日期
     */
    private LocalDate effectiveDate;

    /**
     * 失效日期
     */
    private LocalDate expireDate;

    /**
     * 附件数
     */
    private Integer attachmentCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
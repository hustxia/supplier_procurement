package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 交付达成分析
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_delivery_analysis")
public class SrmDeliveryAnalysis extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 分析期间
     */
    private String period;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 订单数量
     */
    private BigDecimal orderQty;

    /**
     * 已交付数量
     */
    private BigDecimal deliveredQty;

    /**
     * 按期交付数量
     */
    private BigDecimal onTimeQty;

    /**
     * 延迟数量
     */
    private BigDecimal delayQty;

    /**
     * 准时交付率
     */
    private BigDecimal onTimeRate;

    /**
     * 平均延迟天数
     */
    private BigDecimal avgDelayDays;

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
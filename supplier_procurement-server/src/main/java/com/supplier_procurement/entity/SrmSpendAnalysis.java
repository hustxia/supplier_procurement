package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购支出分析
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_spend_analysis")
public class SrmSpendAnalysis extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 分析期间
     */
    private String period;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 物料分类ID
     */
    private Long categoryId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 采购支出
     */
    private BigDecimal spendAmount;

    /**
     * 支出占比
     */
    private BigDecimal spendRatio;

    /**
     * 同比增长
     */
    private BigDecimal yoyRate;

    /**
     * 环比增长
     */
    private BigDecimal momRate;

    /**
     * 预算金额
     */
    private BigDecimal budgetAmount;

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
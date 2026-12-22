package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购KPI快照
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_kpi_snapshot")
public class SrmKpiSnapshot extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * KPI日期
     */
    private LocalDate kpiDate;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 采购金额
     */
    private BigDecimal purchaseAmount;

    /**
     * 订单数量
     */
    private Integer orderCount;

    /**
     * 准时交付率
     */
    private BigDecimal onTimeRate;

    /**
     * 质量合格率
     */
    private BigDecimal qualityPassRate;

    /**
     * 节约金额
     */
    private BigDecimal savingAmount;

    /**
     * 节约率
     */
    private BigDecimal savingRate;

    /**
     * 活跃供应商数
     */
    private Integer activeSupplierCount;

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
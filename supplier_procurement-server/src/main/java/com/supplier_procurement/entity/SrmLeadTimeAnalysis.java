package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购周期分析
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_lead_time_analysis")
public class SrmLeadTimeAnalysis extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 分析期间
     */
    private String period;

    /**
     * 计划周期天数
     */
    private BigDecimal planLeadDays;

    /**
     * 实际周期天数
     */
    private BigDecimal actualLeadDays;

    /**
     * 延迟天数
     */
    private BigDecimal delayDays;

    /**
     * 按期率
     */
    private BigDecimal onTimeRate;

    /**
     * 瓶颈环节
     */
    private String bottleneckNode;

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
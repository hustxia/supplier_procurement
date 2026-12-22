package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 报价成本构成
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_cost_breakdown")
public class SrmCostBreakdown extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 报价明细ID
     */
    private Long quoteItemId;

    /**
     * 成本类型
     */
    private String costType;

    /**
     * 成本金额
     */
    private BigDecimal costAmount;

    /**
     * 成本占比
     */
    private BigDecimal costRatio;

    /**
     * 成本说明
     */
    private String costDesc;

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
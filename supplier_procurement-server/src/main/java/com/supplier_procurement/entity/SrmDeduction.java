package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 扣款单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_deduction")
public class SrmDeduction extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 扣款单号
     */
    private String deductionNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 扣款来源
     */
    private Integer sourceType;

    /**
     * 来源单号
     */
    private String sourceNo;

    /**
     * 扣款原因
     */
    private String deductionReason;

    /**
     * 扣款金额
     */
    private BigDecimal deductionAmount;

    /**
     * 审批状态
     */
    private Integer approveStatus;

    /**
     * 扣款日期
     */
    private LocalDate deductDate;

    /**
     * 扣款状态
     */
    private Integer deductionStatus;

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
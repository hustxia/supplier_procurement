package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 预付款
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_prepayment")
public class SrmPrepayment extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 预付款单号
     */
    private String prepayNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 采购合同ID
     */
    private Long contractId;

    /**
     * 预付比例
     */
    private BigDecimal prepayRatio;

    /**
     * 预付金额
     */
    private BigDecimal prepayAmount;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 付款日期
     */
    private LocalDate payDate;

    /**
     * 已核销金额
     */
    private BigDecimal writeOffAmount;

    /**
     * 预付状态
     */
    private Integer prepayStatus;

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
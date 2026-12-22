package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 付款申请
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_payment")
public class SrmPayment extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 付款单号
     */
    private String payNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 采购合同ID
     */
    private Long contractId;

    /**
     * 付款类型
     */
    private Integer payType;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 申请金额
     */
    private BigDecimal applyAmount;

    /**
     * 币种
     */
    private String currency;

    /**
     * 付款方式
     */
    private String payMethod;

    /**
     * 收款账号
     */
    private String bankAccount;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 付款日期
     */
    private LocalDate payDate;

    /**
     * 实付金额
     */
    private BigDecimal paidAmount;

    /**
     * 付款状态
     */
    private Integer payStatus;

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
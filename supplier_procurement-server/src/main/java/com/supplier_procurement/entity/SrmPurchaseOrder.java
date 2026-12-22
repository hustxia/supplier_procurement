package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购订单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_purchase_order")
public class SrmPurchaseOrder extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单号
     */
    private String orderNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 关联合同ID
     */
    private Long contractId;

    /**
     * 订单类型
     */
    private Integer orderType;

    /**
     * 下单日期
     */
    private LocalDate orderDate;

    /**
     * 币种
     */
    private String currency;

    /**
     * 未税金额
     */
    private BigDecimal totalAmount;

    /**
     * 税额
     */
    private BigDecimal taxAmount;

    /**
     * 价税合计
     */
    private BigDecimal totalWithTax;

    /**
     * 要求交货日期
     */
    private LocalDate deliveryDate;

    /**
     * 交货地址
     */
    private String deliveryAddress;

    /**
     * 付款条件
     */
    private String paymentTerm;

    /**
     * 采购员
     */
    private String buyerName;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 供应商确认状态
     */
    private Integer confirmStatus;

    /**
     * 供应商确认时间
     */
    private LocalDateTime supplierConfirmTime;

    /**
     * 订单状态
     */
    private Integer orderStatus;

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
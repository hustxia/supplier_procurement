package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 收货差异
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_receipt_dispute")
public class SrmReceiptDispute extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 差异单号
     */
    private String disputeNo;

    /**
     * 收货单ID
     */
    private Long receiptId;

    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 差异类型
     */
    private Integer diffType;

    /**
     * 差异数量
     */
    private BigDecimal diffQty;

    /**
     * 差异金额
     */
    private BigDecimal diffAmount;

    /**
     * 差异说明
     */
    private String disputeDesc;

    /**
     * 差异日期
     */
    private LocalDate disputeDate;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 差异状态
     */
    private Integer disputeStatus;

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
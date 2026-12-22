package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 对账明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_settlement_item")
public class SrmSettlementItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商对账单ID
     */
    private Long statementId;

    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 采购发票ID
     */
    private Long invoiceId;

    /**
     * 收货金额
     */
    private BigDecimal receivedAmount;

    /**
     * 开票金额
     */
    private BigDecimal invoicedAmount;

    /**
     * 差异金额
     */
    private BigDecimal diffAmount;

    /**
     * 明细备注
     */
    private String itemRemark;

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
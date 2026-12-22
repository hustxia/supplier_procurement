package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 退货单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_return_order")
public class SrmReturnOrder extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 退货单号
     */
    private String returnNo;

    /**
     * 收货单ID
     */
    private Long receiptId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 退货日期
     */
    private LocalDate returnDate;

    /**
     * 退货数量
     */
    private BigDecimal returnQty;

    /**
     * 退货金额
     */
    private BigDecimal returnAmount;

    /**
     * 退货原因
     */
    private String returnReason;

    /**
     * 退货运送方式
     */
    private String returnTransport;

    /**
     * 退货状态
     */
    private Integer returnStatus;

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
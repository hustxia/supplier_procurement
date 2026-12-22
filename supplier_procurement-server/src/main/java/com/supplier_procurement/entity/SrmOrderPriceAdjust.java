package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 订单价格调整
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_order_price_adjust")
public class SrmOrderPriceAdjust extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 订单明细ID
     */
    private Long orderItemId;

    /**
     * 调价单号
     */
    private String adjustNo;

    /**
     * 调整前单价
     */
    private BigDecimal beforePrice;

    /**
     * 调整后单价
     */
    private BigDecimal afterPrice;

    /**
     * 调价原因
     */
    private String adjustReason;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 调价状态
     */
    private Integer adjustStatus;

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
package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 发货通知单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_shipment_note")
public class SrmShipmentNote extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 发货单号
     */
    private String noteNo;

    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 发货日期
     */
    private LocalDate shipDate;

    /**
     * 承运商
     */
    private String carrier;

    /**
     * 运单号
     */
    private String trackingNo;

    /**
     * 发货总数
     */
    private BigDecimal totalQty;

    /**
     * 发货金额
     */
    private BigDecimal totalAmount;

    /**
     * 收货人
     */
    private String receiver;

    /**
     * 收货日期
     */
    private LocalDate receiveDate;

    /**
     * 发货状态
     */
    private Integer shipStatus;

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
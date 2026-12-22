package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 交货承诺
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_delivery_commitment")
public class SrmDeliveryCommitment extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 承诺数量
     */
    private BigDecimal commitQty;

    /**
     * 承诺交期
     */
    private LocalDate commitDate;

    /**
     * 实际交付数量
     */
    private BigDecimal actualQty;

    /**
     * 实际交付日期
     */
    private LocalDate actualDate;

    /**
     * 延迟天数
     */
    private Integer delayDays;

    /**
     * 延迟原因
     */
    private String delayReason;

    /**
     * 承诺状态
     */
    private Integer commitStatus;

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
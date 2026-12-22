package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 交货排程
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_delivery_plan")
public class SrmDeliveryPlan extends BaseEntity {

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
     * 排程单号
     */
    private String planNo;

    /**
     * 计划交货日期
     */
    private LocalDate planDate;

    /**
     * 计划交货数量
     */
    private BigDecimal planQty;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 运输方式
     */
    private String transportMode;

    /**
     * 联系人
     */
    private String contactName;

    /**
     * 排程状态
     */
    private Integer planStatus;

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
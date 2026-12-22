package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 交期催货
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_delivery_reminder")
public class SrmDeliveryReminder extends BaseEntity {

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
     * 催货单号
     */
    private String remindNo;

    /**
     * 催货日期
     */
    private LocalDate remindDate;

    /**
     * 催货内容
     */
    private String remindContent;

    /**
     * 供应商回复
     */
    private String supplierReply;

    /**
     * 回复日期
     */
    private LocalDate replyDate;

    /**
     * 催货人
     */
    private String reminderName;

    /**
     * 催货状态
     */
    private Integer remindStatus;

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
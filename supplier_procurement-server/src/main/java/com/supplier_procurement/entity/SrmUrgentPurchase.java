package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 紧急采购单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_urgent_purchase")
public class SrmUrgentPurchase extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 紧急采购单号
     */
    private String urgentNo;

    /**
     * 关联请购单ID
     */
    private Long reqId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 采购数量
     */
    private BigDecimal qty;

    /**
     * 紧急原因
     */
    private String urgentReason;

    /**
     * 需求日期
     */
    private LocalDate reqDate;

    /**
     * 加急费用
     */
    private BigDecimal expediteFee;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 紧急单状态
     */
    private Integer urgentStatus;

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
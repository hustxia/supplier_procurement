package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 请购单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_requisition")
public class SrmRequisition extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 请购单号
     */
    private String reqNo;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 请购部门
     */
    private String demandDept;

    /**
     * 请购人
     */
    private String applicant;

    /**
     * 请购日期
     */
    private LocalDate applyDate;

    /**
     * 请购类型
     */
    private Integer reqType;

    /**
     * 请购事由
     */
    private String reqReason;

    /**
     * 预估金额
     */
    private BigDecimal totalAmount;

    /**
     * 紧急程度
     */
    private Integer urgency;

    /**
     * 关联需求计划ID
     */
    private Long planId;

    /**
     * 请购状态
     */
    private Integer reqStatus;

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
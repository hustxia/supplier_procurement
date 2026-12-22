package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 需求计划变更
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_plan_change")
public class SrmPlanChange extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 需求计划ID
     */
    private Long planId;

    /**
     * 变更单号
     */
    private String changeNo;

    /**
     * 变更类型
     */
    private Integer changeType;

    /**
     * 变更前数量
     */
    private BigDecimal beforeQty;

    /**
     * 变更后数量
     */
    private BigDecimal afterQty;

    /**
     * 变更原因
     */
    private String changeReason;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 变更状态
     */
    private Integer changeStatus;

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
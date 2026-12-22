package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 需求计划
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_demand_plan")
public class SrmDemandPlan extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 计划编号
     */
    private String planNo;

    /**
     * 计划名称
     */
    private String planName;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 需求期间
     */
    private String planPeriod;

    /**
     * 需求部门
     */
    private String demandDept;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 编制日期
     */
    private LocalDate planDate;

    /**
     * 预算总额
     */
    private BigDecimal totalAmount;

    /**
     * 计划状态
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
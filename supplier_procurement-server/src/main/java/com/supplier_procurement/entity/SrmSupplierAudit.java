package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商准入审核
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_audit")
public class SrmSupplierAudit extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 审核单号
     */
    private String auditNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 审核类型
     */
    private Integer auditType;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 审核阶段
     */
    private Integer auditStage;

    /**
     * 审核人
     */
    private String auditor;

    /**
     * 审核日期
     */
    private LocalDate auditDate;

    /**
     * 审核结论
     */
    private Integer auditResult;

    /**
     * 审核意见
     */
    private String auditOpinion;

    /**
     * 审核得分
     */
    private BigDecimal totalScore;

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
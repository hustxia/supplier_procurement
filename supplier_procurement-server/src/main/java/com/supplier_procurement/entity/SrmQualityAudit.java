package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商质量审核
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_audit")
public class SrmQualityAudit extends BaseEntity {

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
     * 审核日期
     */
    private LocalDate auditDate;

    /**
     * 审核范围
     */
    private String auditScope;

    /**
     * 审核组长
     */
    private String leadAuditor;

    /**
     * 审核得分
     */
    private BigDecimal auditScore;

    /**
     * 不符合项
     */
    private String findings;

    /**
     * 审核结论
     */
    private Integer auditResult;

    /**
     * 审核状态
     */
    private Integer qualityAuditStatus;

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
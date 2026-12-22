package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购内部审计
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_internal_audit")
public class SrmInternalAudit extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 审计编号
     */
    private String auditNo;

    /**
     * 审计名称
     */
    private String auditName;

    /**
     * 审计类型
     */
    private Integer auditType;

    /**
     * 审计年度
     */
    private String auditYear;

    /**
     * 审计组长
     */
    private String auditLead;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 审计发现
     */
    private String auditFinding;

    /**
     * 审计结论
     */
    private Integer auditResult;

    /**
     * 审计状态
     */
    private Integer internalAuditStatus;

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
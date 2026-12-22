package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 质量审核不符合项
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_audit_item")
public class SrmQualityAuditItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 质量审核ID
     */
    private Long auditId;

    /**
     * 项次
     */
    private String itemNo;

    /**
     * 条款号
     */
    private String clauseNo;

    /**
     * 不符合等级
     */
    private Integer findingLevel;

    /**
     * 不符合描述
     */
    private String findingDesc;

    /**
     * 整改要求
     */
    private String correctiveReq;

    /**
     * 整改期限
     */
    private LocalDate dueDate;

    /**
     * 验证状态
     */
    private Integer verifyStatus;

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
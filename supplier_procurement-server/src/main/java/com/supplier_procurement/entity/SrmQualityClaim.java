package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 质量索赔单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_claim")
public class SrmQualityClaim extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 索赔单号
     */
    private String claimNo;

    /**
     * 质量问题ID
     */
    private Long issueId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 索赔类型
     */
    private Integer claimType;

    /**
     * 索赔金额
     */
    private BigDecimal claimAmount;

    /**
     * 索赔依据
     */
    private String claimEvidence;

    /**
     * 审批状态
     */
    private Integer approveStatus;

    /**
     * 赔付状态
     */
    private Integer payStatus;

    /**
     * 索赔日期
     */
    private LocalDate claimDate;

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
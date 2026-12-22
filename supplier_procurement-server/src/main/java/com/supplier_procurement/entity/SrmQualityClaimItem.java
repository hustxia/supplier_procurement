package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 索赔明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_claim_item")
public class SrmQualityClaimItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 质量索赔单ID
     */
    private Long claimId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 索赔数量
     */
    private BigDecimal claimQty;

    /**
     * 索赔单价
     */
    private BigDecimal unitPrice;

    /**
     * 索赔金额
     */
    private BigDecimal claimAmount;

    /**
     * 计算依据
     */
    private String calcBasis;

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
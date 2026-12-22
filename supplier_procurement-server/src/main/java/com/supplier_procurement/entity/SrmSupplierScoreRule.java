package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 质量评分规则
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_score_rule")
public class SrmSupplierScoreRule extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 规则编码
     */
    private String ruleCode;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 扣分项
     */
    private String deductionItem;

    /**
     * 扣分值
     */
    private BigDecimal deductionScore;

    /**
     * 最大扣分
     */
    private BigDecimal maxDeduction;

    /**
     * 适用范围
     */
    private String applyScope;

    /**
     * 规则状态
     */
    private Integer ruleStatus;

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
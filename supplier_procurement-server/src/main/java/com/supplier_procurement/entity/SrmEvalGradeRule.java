package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评估等级规则
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_grade_rule")
public class SrmEvalGradeRule extends BaseEntity {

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
     * 等级
     */
    private String gradeLevel;

    /**
     * 最低分
     */
    private BigDecimal minScore;

    /**
     * 最高分
     */
    private BigDecimal maxScore;

    /**
     * 物料分配比例
     */
    private BigDecimal materialRatio;

    /**
     * 奖励规则
     */
    private String rewardRule;

    /**
     * 惩罚规则
     */
    private String punishRule;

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
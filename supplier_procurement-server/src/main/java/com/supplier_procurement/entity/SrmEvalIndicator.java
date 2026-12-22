package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评估指标
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_indicator")
public class SrmEvalIndicator extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 评估模板ID
     */
    private Long templateId;

    /**
     * 指标名称
     */
    private String indicatorName;

    /**
     * 指标类型
     */
    private Integer indicatorType;

    /**
     * 权重占比
     */
    private BigDecimal weight;

    /**
     * 满分分值
     */
    private BigDecimal maxScore;

    /**
     * 评分规则
     */
    private String scoringRule;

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
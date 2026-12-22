package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 绩效改进计划
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_improvement")
public class SrmEvalImprovement extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 改进单号
     */
    private String improveNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 评估结果ID
     */
    private Long resultId;

    /**
     * 薄弱项
     */
    private String weakItem;

    /**
     * 目标得分
     */
    private BigDecimal targetScore;

    /**
     * 改进措施
     */
    private String improveMeasure;

    /**
     * 计划日期
     */
    private LocalDate planDate;

    /**
     * 完成期限
     */
    private LocalDate deadline;

    /**
     * 负责人
     */
    private String ownerName;

    /**
     * 改进状态
     */
    private Integer improveStatus;

    /**
     * 效果验证
     */
    private String effectCheck;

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
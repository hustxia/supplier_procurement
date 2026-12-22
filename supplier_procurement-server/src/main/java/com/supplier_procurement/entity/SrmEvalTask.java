package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评估任务
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_task")
public class SrmEvalTask extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务编号
     */
    private String taskNo;

    /**
     * 评估计划ID
     */
    private Long planId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 评估人
     */
    private String evaluator;

    /**
     * 评估日期
     */
    private LocalDate evaluateDate;

    /**
     * 综合得分
     */
    private BigDecimal totalScore;

    /**
     * 评估等级
     */
    private String grade;

    /**
     * 任务状态
     */
    private Integer taskStatus;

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
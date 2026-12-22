package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评估分数调整
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_score_adjust")
public class SrmEvalScoreAdjust extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 评估任务ID
     */
    private Long taskId;

    /**
     * 调整类型
     */
    private Integer adjustType;

    /**
     * 调整前分数
     */
    private BigDecimal beforeScore;

    /**
     * 调整后分数
     */
    private BigDecimal afterScore;

    /**
     * 调整原因
     */
    private String adjustReason;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 审批日期
     */
    private LocalDate approveDate;

    /**
     * 审批状态
     */
    private Integer approveStatus;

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
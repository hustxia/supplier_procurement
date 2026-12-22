package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 问卷答卷
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_portal_survey_answer")
public class SrmPortalSurveyAnswer extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 满意度问卷ID
     */
    private Long questionnaireId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 答卷人
     */
    private String answerPerson;

    /**
     * 答卷时间
     */
    private LocalDateTime answerTime;

    /**
     * 问卷总分
     */
    private BigDecimal totalScore;

    /**
     * 答卷摘要
     */
    private String answerContent;

    /**
     * 答卷状态
     */
    private Integer answerStatus;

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
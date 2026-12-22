package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 满意度问卷
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_portal_questionnaire")
public class SrmPortalQuestionnaire extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 问卷编号
     */
    private String surveyNo;

    /**
     * 问卷标题
     */
    private String surveyTitle;

    /**
     * 调查期间
     */
    private String surveyPeriod;

    /**
     * 题目数量
     */
    private Integer questionCount;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 问卷状态
     */
    private Integer questionnaireStatus;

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
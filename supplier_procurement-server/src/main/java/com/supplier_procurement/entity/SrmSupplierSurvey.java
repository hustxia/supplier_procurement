package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商现场考察
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_survey")
public class SrmSupplierSurvey extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 考察单号
     */
    private String surveyNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 考察日期
     */
    private LocalDate surveyDate;

    /**
     * 考察组成员
     */
    private String surveyTeam;

    /**
     * 产能评估
     */
    private String productionCapacity;

    /**
     * 质量体系
     */
    private String qualitySystem;

    /**
     * 现场评分
     */
    private BigDecimal workshopScore;

    /**
     * 考察报告
     */
    private String reportContent;

    /**
     * 考察结论
     */
    private Integer surveyResult;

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
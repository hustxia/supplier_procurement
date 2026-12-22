package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商质量培训
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_training")
public class SrmQualityTraining extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 培训编号
     */
    private String trainingNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 培训日期
     */
    private LocalDate trainingDate;

    /**
     * 培训主题
     */
    private String trainingTopic;

    /**
     * 培训讲师
     */
    private String trainer;

    /**
     * 参训人数
     */
    private Integer attendeeCount;

    /**
     * 考核得分
     */
    private BigDecimal trainingScore;

    /**
     * 培训结论
     */
    private Integer trainingResult;

    /**
     * 培训状态
     */
    private Integer trainingStatus;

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
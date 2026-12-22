package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评标记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender_evaluation")
public class SrmTenderEvaluation extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 招标项目ID
     */
    private Long tenderId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 评标专家
     */
    private String evaluator;

    /**
     * 技术得分
     */
    private BigDecimal technicalScore;

    /**
     * 商务得分
     */
    private BigDecimal commercialScore;

    /**
     * 价格得分
     */
    private BigDecimal priceScore;

    /**
     * 综合得分
     */
    private BigDecimal totalScore;

    /**
     * 综合排名
     */
    private Integer scoreRank;

    /**
     * 评标日期
     */
    private LocalDate evaluationDate;

    /**
     * 评标意见
     */
    private String evaluationComment;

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
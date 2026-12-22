package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评估结果汇总
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_result")
public class SrmEvalResult extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 考核期间
     */
    private String evalPeriod;

    /**
     * 质量得分
     */
    private BigDecimal qualityScore;

    /**
     * 交付得分
     */
    private BigDecimal deliveryScore;

    /**
     * 成本得分
     */
    private BigDecimal costScore;

    /**
     * 服务得分
     */
    private BigDecimal serviceScore;

    /**
     * 综合得分
     */
    private BigDecimal totalScore;

    /**
     * 评估等级
     */
    private String grade;

    /**
     * 排名
     */
    private Integer rankNo;

    /**
     * 奖惩措施
     */
    private String rewardPunish;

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
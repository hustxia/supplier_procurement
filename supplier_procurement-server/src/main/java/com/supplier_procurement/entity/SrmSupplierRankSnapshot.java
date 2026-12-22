package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商排名快照
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_rank_snapshot")
public class SrmSupplierRankSnapshot extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 分析期间
     */
    private String period;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 供应商分类ID
     */
    private Long categoryId;

    /**
     * 综合得分
     */
    private BigDecimal totalScore;

    /**
     * 综合排名
     */
    private Integer rankNo;

    /**
     * 评估等级
     */
    private String grade;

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
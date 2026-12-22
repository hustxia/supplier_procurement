package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购质量分析
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_analysis")
public class SrmQualityAnalysis extends BaseEntity {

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
     * 物料ID
     */
    private Long materialId;

    /**
     * 检验批次
     */
    private Integer inspectBatch;

    /**
     * 合格批次
     */
    private Integer passBatch;

    /**
     * 批次合格率
     */
    private BigDecimal passRate;

    /**
     * 退货数量
     */
    private BigDecimal returnQty;

    /**
     * 不良率
     */
    private BigDecimal defectRate;

    /**
     * 质量得分
     */
    private BigDecimal qualityScore;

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
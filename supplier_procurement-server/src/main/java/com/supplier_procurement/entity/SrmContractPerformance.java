package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同履约评价
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_contract_performance")
public class SrmContractPerformance extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购合同ID
     */
    private Long contractId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 按期交货率
     */
    private BigDecimal onTimeRate;

    /**
     * 质量合格率
     */
    private BigDecimal qualityPassRate;

    /**
     * 服务评分
     */
    private BigDecimal serviceScore;

    /**
     * 履约总分
     */
    private BigDecimal performanceScore;

    /**
     * 评价日期
     */
    private LocalDate evaluateDate;

    /**
     * 评价人
     */
    private String evaluator;

    /**
     * 评价意见
     */
    private String performanceComment;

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
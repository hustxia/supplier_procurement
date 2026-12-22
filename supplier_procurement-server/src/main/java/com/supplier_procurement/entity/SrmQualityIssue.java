package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 质量问题登记
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_issue")
public class SrmQualityIssue extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 质量问题编号
     */
    private String issueNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 问题来源
     */
    private Integer issueSource;

    /**
     * 发生日期
     */
    private LocalDate issueDate;

    /**
     * 问题描述
     */
    private String issueDesc;

    /**
     * 严重程度
     */
    private Integer severity;

    /**
     * 影响数量
     */
    private BigDecimal affectedQty;

    /**
     * 跟进人
     */
    private String ownerName;

    /**
     * 处理状态
     */
    private Integer issueStatus;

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
package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商质量月报
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_report")
public class SrmQualityReport extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 月报编号
     */
    private String reportNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 报告月份
     */
    private String reportMonth;

    /**
     * 来料数量
     */
    private BigDecimal incomingQty;

    /**
     * 合格数量
     */
    private BigDecimal passQty;

    /**
     * 合格率
     */
    private BigDecimal passRate;

    /**
     * 不良率
     */
    private BigDecimal defectRate;

    /**
     * PPM值
     */
    private BigDecimal ppm;

    /**
     * 报告日期
     */
    private LocalDate reportDate;

    /**
     * 月报状态
     */
    private Integer reportStatus;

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
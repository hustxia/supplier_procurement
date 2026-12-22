package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 供应商质量月报保存 DTO（新增/修改）
 */
@Data
public class SrmQualityReportSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "月报编号长度不能超过64")
    private String reportNo;
    private Long supplierId;
    @Size(max = 8, message = "报告月份长度不能超过8")
    private String reportMonth;
    private BigDecimal incomingQty;
    private BigDecimal passQty;
    private BigDecimal passRate;
    private BigDecimal defectRate;
    private BigDecimal ppm;
    private LocalDate reportDate;
    private Integer reportStatus;
    private Integer sort;
    private Integer status;
    @Size(max = 512, message = "备注长度不能超过512")
    private String remark;
    private Long ownerId;
    private Integer priority;
    @Size(max = 64, message = "来源长度不能超过64")
    private String source;
    @Size(max = 32, message = "版本长度不能超过32")
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
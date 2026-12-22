package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 来料检验单保存 DTO（新增/修改）
 */
@Data
public class SrmInspectionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "检验单号长度不能超过64")
    private String inspectNo;
    private Long receiptId;
    private Long supplierId;
    private Integer inspectType;
    private BigDecimal sampleQty;
    private BigDecimal qualifiedQty;
    private BigDecimal unqualifiedQty;
    private Integer inspectResult;
    @Size(max = 64, message = "检验员长度不能超过64")
    private String inspector;
    private LocalDate inspectDate;
    @Size(max = 64, message = "检验报告号长度不能超过64")
    private String reportNo;
    @Size(max = 255, message = "检验说明长度不能超过255")
    private String conclusion;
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
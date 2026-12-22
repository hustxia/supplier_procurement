package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 不合格处置单保存 DTO（新增/修改）
 */
@Data
public class SrmDefectHandlingSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "处置单号长度不能超过64")
    private String defectNo;
    private Long inspectionId;
    private Long supplierId;
    private Long materialId;
    private BigDecimal defectQty;
    @Size(max = 128, message = "不合格类型长度不能超过128")
    private String defectType;
    private Integer handleMode;
    private BigDecimal claimAmount;
    @Size(max = 255, message = "处置结果长度不能超过255")
    private String handleResult;
    @Size(max = 64, message = "处置人长度不能超过64")
    private String handler;
    private LocalDate handleDate;
    private Integer defectStatus;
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
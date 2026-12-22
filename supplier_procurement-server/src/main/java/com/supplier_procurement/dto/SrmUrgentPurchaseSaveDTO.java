package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 紧急采购单保存 DTO（新增/修改）
 */
@Data
public class SrmUrgentPurchaseSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "紧急采购单号长度不能超过64")
    private String urgentNo;
    private Long reqId;
    private Long materialId;
    private BigDecimal qty;
    @Size(max = 255, message = "紧急原因长度不能超过255")
    private String urgentReason;
    private LocalDate reqDate;
    private BigDecimal expediteFee;
    @Size(max = 64, message = "申请人长度不能超过64")
    private String applicant;
    @Size(max = 64, message = "审批人长度不能超过64")
    private String approver;
    private Integer urgentStatus;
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
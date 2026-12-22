package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 供应商信息变更保存 DTO（新增/修改）
 */
@Data
public class SrmSupplierChangeSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "变更单号长度不能超过64")
    private String changeNo;
    private Long supplierId;
    @Size(max = 64, message = "变更字段长度不能超过64")
    private String changeField;
    @Size(max = 255, message = "变更前值长度不能超过255")
    private String beforeValue;
    @Size(max = 255, message = "变更后值长度不能超过255")
    private String afterValue;
    private LocalDate applyDate;
    @Size(max = 64, message = "申请人长度不能超过64")
    private String applicant;
    private LocalDate approveDate;
    private Integer approveResult;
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
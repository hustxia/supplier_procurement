package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 供应商注册申请保存 DTO（新增/修改）
 */
@Data
public class SrmSupplierRegisterSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "申请编号长度不能超过64")
    private String applyNo;
    @Size(max = 128, message = "供应商名称长度不能超过128")
    private String supplierName;
    @Size(max = 64, message = "统一社会信用代码长度不能超过64")
    private String creditCode;
    @Size(max = 64, message = "法定代表人长度不能超过64")
    private String legalPerson;
    @Size(max = 64, message = "联系人长度不能超过64")
    private String contactName;
    @Size(max = 20, message = "联系电话长度不能超过20")
    private String contactPhone;
    @Size(max = 64, message = "申请品类长度不能超过64")
    private String categoryName;
    private LocalDate applyDate;
    @Size(max = 64, message = "来源渠道长度不能超过64")
    private String sourceChannel;
    private Integer registerStatus;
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
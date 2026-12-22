package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 供应商档案保存 DTO（新增/修改）
 */
@Data
public class SrmSupplierSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "供应商编码长度不能超过64")
    private String supplierNo;
    @Size(max = 128, message = "供应商名称长度不能超过128")
    private String supplierName;
    @Size(max = 64, message = "供应商简称长度不能超过64")
    private String shortName;
    private Long categoryId;
    private Integer supplierType;
    @Size(max = 64, message = "统一社会信用代码长度不能超过64")
    private String creditCode;
    @Size(max = 64, message = "法定代表人长度不能超过64")
    private String legalPerson;
    private BigDecimal registeredCapital;
    @Size(max = 255, message = "注册地址长度不能超过255")
    private String regAddress;
    @Size(max = 64, message = "联系人长度不能超过64")
    private String contactName;
    @Size(max = 20, message = "联系电话长度不能超过20")
    private String contactPhone;
    @Size(max = 64, message = "电子邮箱长度不能超过64")
    private String email;
    @Size(max = 128, message = "开户银行长度不能超过128")
    private String bankName;
    @Size(max = 64, message = "银行账号长度不能超过64")
    private String bankAccount;
    @Size(max = 64, message = "纳税人识别号长度不能超过64")
    private String taxNo;
    private Integer cooperationLevel;
    private LocalDate firstCoopDate;
    private Integer auditStatus;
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
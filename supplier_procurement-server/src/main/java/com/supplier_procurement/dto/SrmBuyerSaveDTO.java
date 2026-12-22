package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 采购员档案保存 DTO（新增/修改）
 */
@Data
public class SrmBuyerSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "采购员工号长度不能超过32")
    private String buyerNo;
    @Size(max = 64, message = "采购员姓名长度不能超过64")
    private String buyerName;
    private Long orgId;
    @Size(max = 20, message = "联系电话长度不能超过20")
    private String phone;
    @Size(max = 64, message = "电子邮箱长度不能超过64")
    private String email;
    private Integer buyerLevel;
    @Size(max = 128, message = "擅长品类长度不能超过128")
    private String specialty;
    private BigDecimal maxAmount;
    private LocalDate entryDate;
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
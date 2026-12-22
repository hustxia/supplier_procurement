package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 物料档案保存 DTO（新增/修改）
 */
@Data
public class SrmMaterialSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "物料编码长度不能超过64")
    private String materialNo;
    @Size(max = 128, message = "物料名称长度不能超过128")
    private String materialName;
    private Long categoryId;
    @Size(max = 255, message = "规格型号长度不能超过255")
    private String specification;
    @Size(max = 32, message = "计量单位长度不能超过32")
    private String unit;
    @Size(max = 64, message = "品牌长度不能超过64")
    private String brand;
    private Integer materialType;
    private BigDecimal standardPrice;
    private BigDecimal taxRate;
    private BigDecimal safetyStock;
    private Integer shelfLifeDays;
    private Integer isKeyMaterial;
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
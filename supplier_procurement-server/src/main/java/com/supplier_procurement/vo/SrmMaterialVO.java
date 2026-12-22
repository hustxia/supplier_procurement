package com.supplier_procurement.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 物料档案 VO
 */
@Data
public class SrmMaterialVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String materialNo;
    private String materialName;
    private Long categoryId;
    private String specification;
    private String unit;
    private String brand;
    private Integer materialType;
    private BigDecimal standardPrice;
    private BigDecimal taxRate;
    private BigDecimal safetyStock;
    private Integer shelfLifeDays;
    private Integer isKeyMaterial;
    private Integer sort;
    private Integer status;
    private String remark;
    private Long ownerId;
    private Integer priority;
    private String source;
    private String version;
    private LocalDate effectiveDate;
    private LocalDate expireDate;
    private Integer attachmentCount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
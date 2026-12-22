package com.supplier_procurement.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 装箱清单 VO
 */
@Data
public class SrmShipmentPackingVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long noteId;
    private String packageNo;
    private String packageType;
    private Integer packageCount;
    private BigDecimal grossWeight;
    private BigDecimal netWeight;
    private BigDecimal volume;
    private String packer;
    private Integer packingStatus;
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
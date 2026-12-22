package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 询价单保存 DTO（新增/修改）
 */
@Data
public class SrmRfqSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "询价单号长度不能超过64")
    private String rfqNo;
    @Size(max = 128, message = "询价标题长度不能超过128")
    private String rfqTitle;
    private Long materialId;
    private BigDecimal qty;
    @Size(max = 32, message = "计量单位长度不能超过32")
    private String unit;
    @Size(max = 255, message = "质量要求长度不能超过255")
    private String qualityReq;
    @Size(max = 128, message = "交货地点长度不能超过128")
    private String deliveryPlace;
    private LocalDate deliveryDate;
    private LocalDateTime quoteDeadline;
    @Size(max = 64, message = "采购员长度不能超过64")
    private String buyerName;
    private Integer rfqStatus;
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
package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 发货通知单保存 DTO（新增/修改）
 */
@Data
public class SrmShipmentNoteSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "发货单号长度不能超过64")
    private String noteNo;
    private Long orderId;
    private Long supplierId;
    private LocalDate shipDate;
    @Size(max = 64, message = "承运商长度不能超过64")
    private String carrier;
    @Size(max = 64, message = "运单号长度不能超过64")
    private String trackingNo;
    private BigDecimal totalQty;
    private BigDecimal totalAmount;
    @Size(max = 64, message = "收货人长度不能超过64")
    private String receiver;
    private LocalDate receiveDate;
    private Integer shipStatus;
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
package com.supplier_procurement.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 订单价格调整保存 DTO（新增/修改）
 */
@Data
public class SrmOrderPriceAdjustSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long orderId;
    private Long orderItemId;
    @Size(max = 64, message = "调价单号长度不能超过64")
    private String adjustNo;
    private BigDecimal beforePrice;
    private BigDecimal afterPrice;
    @Size(max = 512, message = "调价原因长度不能超过512")
    private String adjustReason;
    private LocalDate applyDate;
    @Size(max = 64, message = "审批人长度不能超过64")
    private String approver;
    private Integer adjustStatus;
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
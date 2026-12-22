package com.supplier_procurement.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 采购订单 VO
 */
@Data
public class SrmPurchaseOrderVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String orderNo;
    private Long supplierId;
    private Long orgId;
    private Long contractId;
    private Integer orderType;
    private LocalDate orderDate;
    private String currency;
    private BigDecimal totalAmount;
    private BigDecimal taxAmount;
    private BigDecimal totalWithTax;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private String paymentTerm;
    private String buyerName;
    private String approver;
    private Integer confirmStatus;
    private LocalDateTime supplierConfirmTime;
    private Integer orderStatus;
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
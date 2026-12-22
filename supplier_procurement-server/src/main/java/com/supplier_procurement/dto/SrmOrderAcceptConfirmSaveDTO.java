package com.supplier_procurement.dto;

import java.time.LocalDateTime;
import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 订单接收确认保存 DTO（新增/修改）
 */
@Data
public class SrmOrderAcceptConfirmSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long orderId;
    private Long supplierId;
    @Size(max = 64, message = "确认单号长度不能超过64")
    private String confirmNo;
    private LocalDateTime confirmTime;
    @Size(max = 64, message = "确认人长度不能超过64")
    private String confirmPerson;
    private Integer confirmResult;
    @Size(max = 255, message = "拒单原因长度不能超过255")
    private String rejectReason;
    private LocalDate promisedDate;
    private Integer confirmAcceptStatus;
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
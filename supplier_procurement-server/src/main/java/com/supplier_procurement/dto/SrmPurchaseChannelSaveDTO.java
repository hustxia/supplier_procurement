package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 采购渠道保存 DTO（新增/修改）
 */
@Data
public class SrmPurchaseChannelSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "渠道编码长度不能超过32")
    private String channelCode;
    @Size(max = 128, message = "渠道名称长度不能超过128")
    private String channelName;
    private Integer channelType;
    private Long supplierId;
    @Size(max = 255, message = "平台地址长度不能超过255")
    private String platformUrl;
    @Size(max = 64, message = "联系人长度不能超过64")
    private String contactName;
    @Size(max = 64, message = "采购账号长度不能超过64")
    private String accountName;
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
package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 贸易条款保存 DTO（新增/修改）
 */
@Data
public class SrmIncotermSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "条款编码长度不能超过32")
    private String termCode;
    @Size(max = 64, message = "条款名称长度不能超过64")
    private String termName;
    @Size(max = 64, message = "英文名称长度不能超过64")
    private String termNameEn;
    @Size(max = 255, message = "交货规则长度不能超过255")
    private String deliveryRule;
    @Size(max = 255, message = "风险转移说明长度不能超过255")
    private String riskTransfer;
    @Size(max = 512, message = "条款说明长度不能超过512")
    private String termDesc;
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
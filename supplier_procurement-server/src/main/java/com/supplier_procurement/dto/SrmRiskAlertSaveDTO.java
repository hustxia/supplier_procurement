package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 风险预警保存 DTO（新增/修改）
 */
@Data
public class SrmRiskAlertSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "预警编号长度不能超过64")
    private String alertNo;
    private Long supplierId;
    private Long riskId;
    private Integer alertLevel;
    @Size(max = 512, message = "预警内容长度不能超过512")
    private String alertContent;
    private LocalDate alertDate;
    @Size(max = 128, message = "触发规则长度不能超过128")
    private String triggerRule;
    @Size(max = 64, message = "处理人长度不能超过64")
    private String handler;
    private Integer alertStatus;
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
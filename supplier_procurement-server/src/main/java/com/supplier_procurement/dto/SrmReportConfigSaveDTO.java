package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 报表配置保存 DTO（新增/修改）
 */
@Data
public class SrmReportConfigSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "报表编码长度不能超过32")
    private String reportCode;
    @Size(max = 128, message = "报表名称长度不能超过128")
    private String reportName;
    private Integer reportType;
    @Size(max = 255, message = "统计维度长度不能超过255")
    private String dimensionDesc;
    @Size(max = 32, message = "图表类型长度不能超过32")
    private String chartType;
    @Size(max = 32, message = "刷新周期长度不能超过32")
    private String refreshCycle;
    private Integer reportStatus;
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
package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 利益冲突申报保存 DTO（新增/修改）
 */
@Data
public class SrmConflictInterestSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "申报编号长度不能超过64")
    private String declareNo;
    @Size(max = 64, message = "申报人长度不能超过64")
    private String employeeName;
    @Size(max = 64, message = "所属部门长度不能超过64")
    private String deptName;
    private Long supplierId;
    @Size(max = 128, message = "关联关系长度不能超过128")
    private String relationship;
    private LocalDate declareDate;
    @Size(max = 512, message = "申报内容长度不能超过512")
    private String declareContent;
    @Size(max = 64, message = "审核人长度不能超过64")
    private String handler;
    private Integer declareStatus;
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
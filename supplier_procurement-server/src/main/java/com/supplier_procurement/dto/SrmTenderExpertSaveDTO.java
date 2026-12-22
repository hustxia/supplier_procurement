package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 评标专家保存 DTO（新增/修改）
 */
@Data
public class SrmTenderExpertSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "专家编号长度不能超过64")
    private String expertNo;
    @Size(max = 64, message = "专家姓名长度不能超过64")
    private String expertName;
    @Size(max = 128, message = "所属单位长度不能超过128")
    private String orgName;
    @Size(max = 64, message = "专业领域长度不能超过64")
    private String specialty;
    @Size(max = 32, message = "职称长度不能超过32")
    private String title;
    @Size(max = 64, message = "专家证书号长度不能超过64")
    private String certNo;
    @Size(max = 255, message = "回避单位长度不能超过255")
    private String avoidSupplier;
    private Integer expertStatus;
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
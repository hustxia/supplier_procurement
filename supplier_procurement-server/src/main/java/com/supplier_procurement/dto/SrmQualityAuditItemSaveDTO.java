package com.supplier_procurement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 质量审核不符合项保存 DTO（新增/修改）
 */
@Data
public class SrmQualityAuditItemSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long auditId;
    @Size(max = 32, message = "项次长度不能超过32")
    private String itemNo;
    @Size(max = 32, message = "条款号长度不能超过32")
    private String clauseNo;
    private Integer findingLevel;
    @Size(max = 512, message = "不符合描述长度不能超过512")
    private String findingDesc;
    @Size(max = 512, message = "整改要求长度不能超过512")
    private String correctiveReq;
    private LocalDate dueDate;
    private Integer verifyStatus;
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
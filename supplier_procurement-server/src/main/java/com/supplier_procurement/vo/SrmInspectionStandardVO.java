package com.supplier_procurement.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 检验标准 VO
 */
@Data
public class SrmInspectionStandardVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String standardCode;
    private Long materialId;
    private String checkItem;
    private String standardValue;
    private String tolerance;
    private String checkMethod;
    private Integer inspectLevel;
    private Integer standardStatus;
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
package com.supplier_procurement.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * 纠正措施单 VO
 */
@Data
public class SrmCorrectiveActionVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String scarNo;
    private Long issueId;
    private Long supplierId;
    private LocalDate requireDate;
    private LocalDate replyDeadline;
    private String rootCause;
    private String correctiveAction;
    private String preventiveAction;
    private String supplierReply;
    private Integer verifyResult;
    private LocalDate verifyDate;
    private Integer scarStatus;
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
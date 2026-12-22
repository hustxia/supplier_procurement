package com.supplier_procurement.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 库存周转分析 VO
 */
@Data
public class SrmStockAnalysisVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long materialId;
    private String warehouse;
    private String period;
    private BigDecimal beginQty;
    private BigDecimal inQty;
    private BigDecimal outQty;
    private BigDecimal endQty;
    private BigDecimal turnoverRate;
    private BigDecimal turnoverDays;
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
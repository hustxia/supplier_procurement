package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 库存周转分析
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_stock_analysis")
public class SrmStockAnalysis extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 仓库
     */
    private String warehouse;

    /**
     * 分析期间
     */
    private String period;

    /**
     * 期初库存
     */
    private BigDecimal beginQty;

    /**
     * 入库数量
     */
    private BigDecimal inQty;

    /**
     * 出库数量
     */
    private BigDecimal outQty;

    /**
     * 期末库存
     */
    private BigDecimal endQty;

    /**
     * 周转率
     */
    private BigDecimal turnoverRate;

    /**
     * 周转天数
     */
    private BigDecimal turnoverDays;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 责任人ID
     */
    private Long ownerId;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 来源
     */
    private String source;

    /**
     * 版本
     */
    private String version;

    /**
     * 生效日期
     */
    private LocalDate effectiveDate;

    /**
     * 失效日期
     */
    private LocalDate expireDate;

    /**
     * 附件数
     */
    private Integer attachmentCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
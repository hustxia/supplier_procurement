package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购降本分析
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_saving_analysis")
public class SrmSavingAnalysis extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 分析期间
     */
    private String period;

    /**
     * 物料分类ID
     */
    private Long categoryId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 基准单价
     */
    private BigDecimal basePrice;

    /**
     * 实际单价
     */
    private BigDecimal actualPrice;

    /**
     * 单位节约
     */
    private BigDecimal unitSaving;

    /**
     * 节约总额
     */
    private BigDecimal savingAmount;

    /**
     * 节约率
     */
    private BigDecimal savingRate;

    /**
     * 降本负责人
     */
    private String ownerName;

    /**
     * 降本方式
     */
    private String savingMethod;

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
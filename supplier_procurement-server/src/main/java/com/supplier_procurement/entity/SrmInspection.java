package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 来料检验单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_inspection")
public class SrmInspection extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 检验单号
     */
    private String inspectNo;

    /**
     * 收货单ID
     */
    private Long receiptId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 检验类型
     */
    private Integer inspectType;

    /**
     * 抽样数量
     */
    private BigDecimal sampleQty;

    /**
     * 检验合格数
     */
    private BigDecimal qualifiedQty;

    /**
     * 不合格数
     */
    private BigDecimal unqualifiedQty;

    /**
     * 检验结论
     */
    private Integer inspectResult;

    /**
     * 检验员
     */
    private String inspector;

    /**
     * 检验日期
     */
    private LocalDate inspectDate;

    /**
     * 检验报告号
     */
    private String reportNo;

    /**
     * 检验说明
     */
    private String conclusion;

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
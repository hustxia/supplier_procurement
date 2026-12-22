package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商样品试用
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_sample")
public class SrmSupplierSample extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 样品单号
     */
    private String sampleNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 送样日期
     */
    private LocalDate sampleDate;

    /**
     * 送样数量
     */
    private BigDecimal sampleQty;

    /**
     * 检测项目
     */
    private String testItem;

    /**
     * 检测结论
     */
    private Integer testResult;

    /**
     * 试用评分
     */
    private BigDecimal testScore;

    /**
     * 测试人
     */
    private String tester;

    /**
     * 试用结论
     */
    private String trialConclusion;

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
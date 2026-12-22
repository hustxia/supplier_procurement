package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 抽样记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_inspection_sample")
public class SrmInspectionSample extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 来料检验单ID
     */
    private Long inspectionId;

    /**
     * 样本编号
     */
    private String sampleNo;

    /**
     * 抽样数量
     */
    private BigDecimal sampleQty;

    /**
     * 抽样批次
     */
    private String sampleBatch;

    /**
     * 抽样位置
     */
    private String sampleLocation;

    /**
     * 抽样时间
     */
    private LocalDateTime sampleTime;

    /**
     * 抽样人
     */
    private String sampler;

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
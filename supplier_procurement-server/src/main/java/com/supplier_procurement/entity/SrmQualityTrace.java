package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 质量追溯
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_trace")
public class SrmQualityTrace extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 追溯编号
     */
    private String traceNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 关联订单ID
     */
    private Long orderId;

    /**
     * 关联收货单ID
     */
    private Long receiptId;

    /**
     * 追溯时间
     */
    private LocalDateTime traceTime;

    /**
     * 追溯结果
     */
    private String traceResult;

    /**
     * 追溯状态
     */
    private Integer traceStatus;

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
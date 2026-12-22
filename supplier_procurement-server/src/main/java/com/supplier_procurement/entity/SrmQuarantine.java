package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 隔离处置
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quarantine")
public class SrmQuarantine extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 来料检验单ID
     */
    private Long inspectionId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 隔离数量
     */
    private BigDecimal quarantineQty;

    /**
     * 隔离位置
     */
    private String quarantineLocation;

    /**
     * 隔离开始
     */
    private LocalDate quarantineStart;

    /**
     * 隔离结束
     */
    private LocalDate quarantineEnd;

    /**
     * 放行数量
     */
    private BigDecimal releaseQty;

    /**
     * 隔离负责人
     */
    private String quarantineOwner;

    /**
     * 隔离状态
     */
    private Integer quarantineStatus;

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
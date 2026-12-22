package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 需求池
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_demand_pool")
public class SrmDemandPool extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 需求池编号
     */
    private String poolNo;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 需求总量
     */
    private BigDecimal totalQty;

    /**
     * 已归集数量
     */
    private BigDecimal pooledQty;

    /**
     * 可分配数量
     */
    private BigDecimal availableQty;

    /**
     * 归集日期
     */
    private LocalDate poolDate;

    /**
     * 需求来源数
     */
    private Integer sourceCount;

    /**
     * 归集状态
     */
    private Integer poolStatus;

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
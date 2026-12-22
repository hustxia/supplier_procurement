package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 物料需求明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_material_requirement")
public class SrmMaterialRequirement extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 需求计算单号
     */
    private String mrNo;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 需求日期
     */
    private LocalDate needDate;

    /**
     * 净需求
     */
    private BigDecimal netQty;

    /**
     * 现有库存
     */
    private BigDecimal onHandQty;

    /**
     * 已分配量
     */
    private BigDecimal allocatedQty;

    /**
     * 缺口数量
     */
    private BigDecimal shortageQty;

    /**
     * 建议下单日
     */
    private LocalDate planOrderDate;

    /**
     * 需求状态
     */
    private Integer mrStatus;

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
package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 物料技术规格
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_material_spec")
public class SrmMaterialSpec extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 规格参数
     */
    private String specParam;

    /**
     * 参数值
     */
    private String specValue;

    /**
     * 参数单位
     */
    private String specUnit;

    /**
     * 是否关键参数
     */
    private Integer isKeyParam;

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
package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 物料档案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_material")
public class SrmMaterial extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 物料编码
     */
    private String materialNo;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 物料分类ID
     */
    private Long categoryId;

    /**
     * 规格型号
     */
    private String specification;

    /**
     * 计量单位
     */
    private String unit;

    /**
     * 品牌
     */
    private String brand;

    /**
     * 物料类型
     */
    private Integer materialType;

    /**
     * 参考单价
     */
    private BigDecimal standardPrice;

    /**
     * 税率
     */
    private BigDecimal taxRate;

    /**
     * 安全库存
     */
    private BigDecimal safetyStock;

    /**
     * 保质期天数
     */
    private Integer shelfLifeDays;

    /**
     * 是否关键物料
     */
    private Integer isKeyMaterial;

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
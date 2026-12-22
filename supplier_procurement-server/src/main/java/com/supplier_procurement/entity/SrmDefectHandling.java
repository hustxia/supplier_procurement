package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 不合格处置单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_defect_handling")
public class SrmDefectHandling extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 处置单号
     */
    private String defectNo;

    /**
     * 来料检验单ID
     */
    private Long inspectionId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 不合格数量
     */
    private BigDecimal defectQty;

    /**
     * 不合格类型
     */
    private String defectType;

    /**
     * 处置方式
     */
    private Integer handleMode;

    /**
     * 索赔金额
     */
    private BigDecimal claimAmount;

    /**
     * 处置结果
     */
    private String handleResult;

    /**
     * 处置人
     */
    private String handler;

    /**
     * 处置日期
     */
    private LocalDate handleDate;

    /**
     * 处置状态
     */
    private Integer defectStatus;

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
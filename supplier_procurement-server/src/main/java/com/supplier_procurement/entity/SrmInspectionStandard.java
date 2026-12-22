package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 检验标准
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_inspection_standard")
public class SrmInspectionStandard extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 标准编码
     */
    private String standardCode;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 检验项目
     */
    private String checkItem;

    /**
     * 标准值
     */
    private String standardValue;

    /**
     * 允差
     */
    private String tolerance;

    /**
     * 检验方法
     */
    private String checkMethod;

    /**
     * 检验水平
     */
    private Integer inspectLevel;

    /**
     * 标准状态
     */
    private Integer standardStatus;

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
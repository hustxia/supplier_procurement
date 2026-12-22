package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 检测设备
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_inspection_equipment")
public class SrmInspectionEquipment extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 设备编号
     */
    private String equipmentNo;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 设备型号
     */
    private String model;

    /**
     * 精度等级
     */
    private String accuracyLevel;

    /**
     * 校准日期
     */
    private LocalDate calibrationDate;

    /**
     * 下次校准日期
     */
    private LocalDate nextCalibrationDate;

    /**
     * 设备责任人
     */
    private String ownerName;

    /**
     * 校准状态
     */
    private Integer calibrationStatus;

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
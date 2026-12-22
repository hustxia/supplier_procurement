package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 物流轨迹明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_shipment_track_event")
public class SrmShipmentTrackEvent extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 发货通知单ID
     */
    private Long noteId;

    /**
     * 轨迹编号
     */
    private String trackNo;

    /**
     * 事件时间
     */
    private LocalDateTime eventTime;

    /**
     * 事件地点
     */
    private String eventLocation;

    /**
     * 事件描述
     */
    private String eventDesc;

    /**
     * 操作人
     */
    private String operatorName;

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
package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 物流跟踪
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_logistics_track")
public class SrmLogisticsTrack extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 发货通知单ID
     */
    private Long noteId;

    /**
     * 物流承运商
     */
    private String carrier;

    /**
     * 物流运单号
     */
    private String waybillNo;

    /**
     * 起运地
     */
    private String departurePlace;

    /**
     * 目的地
     */
    private String arrivalPlace;

    /**
     * 物流状态
     */
    private Integer trackStatus;

    /**
     * 最新位置
     */
    private String latestLocation;

    /**
     * 预计到达时间
     */
    private LocalDateTime estimatedArrival;

    /**
     * 签收人
     */
    private String signPerson;

    /**
     * 签收时间
     */
    private LocalDateTime signTime;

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
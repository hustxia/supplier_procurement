package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 质量例会
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quality_meeting")
public class SrmQualityMeeting extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 会议编号
     */
    private String meetingNo;

    /**
     * 会议日期
     */
    private LocalDate meetingDate;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 主持人
     */
    private String chairman;

    /**
     * 参会人员
     */
    private String attendees;

    /**
     * 会议议题
     */
    private String meetingTopic;

    /**
     * 会议决议
     */
    private String meetingResult;

    /**
     * 会议状态
     */
    private Integer meetingStatus;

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
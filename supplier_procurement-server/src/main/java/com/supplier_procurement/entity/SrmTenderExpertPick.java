package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 专家抽取记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender_expert_pick")
public class SrmTenderExpertPick extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 招标项目ID
     */
    private Long tenderId;

    /**
     * 评标专家ID
     */
    private Long expertId;

    /**
     * 抽取时间
     */
    private LocalDateTime pickTime;

    /**
     * 抽取方式
     */
    private Integer pickMethod;

    /**
     * 是否回避
     */
    private Integer avoidFlag;

    /**
     * 参加确认
     */
    private Integer confirmStatus;

    /**
     * 确认时间
     */
    private LocalDateTime confirmTime;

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
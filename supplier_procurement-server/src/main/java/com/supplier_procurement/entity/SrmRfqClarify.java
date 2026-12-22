package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 询价澄清
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_rfq_clarify")
public class SrmRfqClarify extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 澄清编号
     */
    private String clarifyNo;

    /**
     * 询价单ID
     */
    private Long rfqId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 提问内容
     */
    private String questionContent;

    /**
     * 澄清回复
     */
    private String answerContent;

    /**
     * 提问时间
     */
    private LocalDateTime askTime;

    /**
     * 回复时间
     */
    private LocalDateTime replyTime;

    /**
     * 回复人
     */
    private String replyBy;

    /**
     * 澄清状态
     */
    private Integer clarifyStatus;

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
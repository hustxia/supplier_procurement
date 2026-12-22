package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 招标答疑
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender_question")
public class SrmTenderQuestion extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 招标项目ID
     */
    private Long tenderId;

    /**
     * 答疑编号
     */
    private String questionNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 问题内容
     */
    private String questionContent;

    /**
     * 答疑内容
     */
    private String answerContent;

    /**
     * 提问时间
     */
    private LocalDateTime questionTime;

    /**
     * 答疑时间
     */
    private LocalDateTime answerTime;

    /**
     * 答疑人
     */
    private String answerBy;

    /**
     * 答疑状态
     */
    private Integer qaStatus;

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
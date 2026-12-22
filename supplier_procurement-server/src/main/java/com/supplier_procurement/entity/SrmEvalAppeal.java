package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评估申诉
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_appeal")
public class SrmEvalAppeal extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 申诉编号
     */
    private String appealNo;

    /**
     * 评估任务ID
     */
    private Long taskId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 申诉理由
     */
    private String appealReason;

    /**
     * 申诉依据
     */
    private String evidence;

    /**
     * 申诉日期
     */
    private LocalDate applyDate;

    /**
     * 答复内容
     */
    private String replyContent;

    /**
     * 答复日期
     */
    private LocalDate replyDate;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 申诉状态
     */
    private Integer appealStatus;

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
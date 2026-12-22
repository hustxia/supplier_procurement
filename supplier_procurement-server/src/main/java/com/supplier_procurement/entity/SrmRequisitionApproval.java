package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 请购审批记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_requisition_approval")
public class SrmRequisitionApproval extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 请购单ID
     */
    private Long reqId;

    /**
     * 审批节点
     */
    private String nodeName;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 审批动作
     */
    private Integer approveAction;

    /**
     * 审批时间
     */
    private LocalDateTime approveTime;

    /**
     * 审批意见
     */
    private String approveOpinion;

    /**
     * 节点顺序
     */
    private Integer sequenceNo;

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
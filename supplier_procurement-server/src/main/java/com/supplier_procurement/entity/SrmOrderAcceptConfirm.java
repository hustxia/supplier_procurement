package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 订单接收确认
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_order_accept_confirm")
public class SrmOrderAcceptConfirm extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 确认单号
     */
    private String confirmNo;

    /**
     * 确认时间
     */
    private LocalDateTime confirmTime;

    /**
     * 确认人
     */
    private String confirmPerson;

    /**
     * 确认结果
     */
    private Integer confirmResult;

    /**
     * 拒单原因
     */
    private String rejectReason;

    /**
     * 承诺交期
     */
    private LocalDate promisedDate;

    /**
     * 确认状态
     */
    private Integer confirmAcceptStatus;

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
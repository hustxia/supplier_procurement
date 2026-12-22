package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 订单物料分配
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_order_allocation")
public class SrmOrderAllocation extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 订单明细ID
     */
    private Long orderItemId;

    /**
     * 仓库
     */
    private String warehouse;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 分配数量
     */
    private BigDecimal allocateQty;

    /**
     * 分配日期
     */
    private LocalDate allocateDate;

    /**
     * 分配人
     */
    private String allocatePerson;

    /**
     * 分配状态
     */
    private Integer allocateStatus;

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
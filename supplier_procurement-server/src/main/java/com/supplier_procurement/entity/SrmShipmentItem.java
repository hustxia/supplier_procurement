package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 发货明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_shipment_item")
public class SrmShipmentItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 发货通知单ID
     */
    private Long noteId;

    /**
     * 订单明细ID
     */
    private Long orderItemId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 发货数量
     */
    private BigDecimal qty;

    /**
     * 生产批号
     */
    private String batchNo;

    /**
     * 生产日期
     */
    private LocalDate productionDate;

    /**
     * 失效日期
     */
    private LocalDate shelfExpireDate;

    /**
     * 明细备注
     */
    private String itemRemark;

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
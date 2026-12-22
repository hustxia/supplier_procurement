package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 上架入库记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_receipt_shelf")
public class SrmReceiptShelf extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 收货单ID
     */
    private Long receiptId;

    /**
     * 收货明细ID
     */
    private Long receiptItemId;

    /**
     * 仓库
     */
    private String warehouse;

    /**
     * 库位编码
     */
    private String locationCode;

    /**
     * 上架数量
     */
    private BigDecimal shelfQty;

    /**
     * 上架日期
     */
    private LocalDate shelfDate;

    /**
     * 上架人
     */
    private String shelfPerson;

    /**
     * 上架状态
     */
    private Integer shelfStatus;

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
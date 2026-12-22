package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 招标文件
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender_document")
public class SrmTenderDocument extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 招标项目ID
     */
    private Long tenderId;

    /**
     * 文件编号
     */
    private String docNo;

    /**
     * 文件名称
     */
    private String docName;

    /**
     * 文件类型
     */
    private Integer docType;

    /**
     * 文件版本
     */
    private String docVersion;

    /**
     * 文件地址
     */
    private String fileUrl;

    /**
     * 发售日期
     */
    private LocalDate releaseDate;

    /**
     * 发售人
     */
    private String releaseBy;

    /**
     * 文件状态
     */
    private Integer docStatus;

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
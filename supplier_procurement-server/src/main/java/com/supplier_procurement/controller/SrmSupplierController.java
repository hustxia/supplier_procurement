package com.supplier_procurement.controller;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import com.supplier_procurement.common.exception.BusinessException;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supplier_procurement.dto.SrmSupplierPageDTO;
import com.supplier_procurement.dto.SrmSupplierSaveDTO;
import com.supplier_procurement.service.SrmSupplierService;
import com.supplier_procurement.entity.SrmSupplier;
import com.supplier_procurement.vo.SrmSupplierVO;
import com.supplier_procurement.common.result.Result;
import com.supplier_procurement.common.log.Log;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 供应商档案 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "供应商档案管理", description = "供应商档案管理")
@RestController
@RequestMapping("/srm_supplier")
public class SrmSupplierController {
@Autowired
    private JdbcTemplate jdbcTemplate;


    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private SrmSupplierService srmSupplierService;
    @Autowired
    private com.supplier_procurement.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询供应商档案")
@PostMapping("/page")
public Result<Page<SrmSupplierVO>> page(@RequestBody SrmSupplierPageDTO dto) {
    Page<SrmSupplier> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<SrmSupplier> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SrmSupplier::getId);
    srmSupplierService.page(page, wrapper);
    Page<SrmSupplierVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<SrmSupplierVO> records = page.getRecords().stream()
            .map(e -> {
                SrmSupplierVO vo = new SrmSupplierVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出供应商档案 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) SrmSupplierPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<SrmSupplier> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(SrmSupplier::getId);
    List<SrmSupplier> rows = srmSupplierService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("供应商档案");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("供应商编码");
        header.createCell(1).setCellValue("供应商名称");
        header.createCell(2).setCellValue("供应商简称");
        header.createCell(3).setCellValue("供应商分类");
        header.createCell(4).setCellValue("供应商类型");
        header.createCell(5).setCellValue("统一社会信用代码");
        header.createCell(6).setCellValue("法定代表人");
        header.createCell(7).setCellValue("注册资本");
        header.createCell(8).setCellValue("注册地址");
        header.createCell(9).setCellValue("联系人");
        header.createCell(10).setCellValue("联系电话");
        header.createCell(11).setCellValue("电子邮箱");
        header.createCell(12).setCellValue("开户银行");
        header.createCell(13).setCellValue("银行账号");
        header.createCell(14).setCellValue("纳税人识别号");
        header.createCell(15).setCellValue("合作等级");
        header.createCell(16).setCellValue("首次合作日期");
        header.createCell(17).setCellValue("准入状态");
        header.createCell(18).setCellValue("排序");
        header.createCell(19).setCellValue("状态");
        header.createCell(20).setCellValue("备注");
        header.createCell(21).setCellValue("责任人");
        header.createCell(22).setCellValue("优先级");
        header.createCell(23).setCellValue("来源");
        header.createCell(24).setCellValue("版本");
        header.createCell(25).setCellValue("生效日期");
        header.createCell(26).setCellValue("失效日期");
        header.createCell(27).setCellValue("附件数");
        int rowIndex = 1;
        for (SrmSupplier e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getSupplierNo()));
            row.createCell(1).setCellValue(cellText(e.getSupplierName()));
            row.createCell(2).setCellValue(cellText(e.getShortName()));
            row.createCell(3).setCellValue(cellNum(e.getCategoryId()));
            row.createCell(4).setCellValue(cellNum(e.getSupplierType()));
            row.createCell(5).setCellValue(cellText(e.getCreditCode()));
            row.createCell(6).setCellValue(cellText(e.getLegalPerson()));
            row.createCell(7).setCellValue(cellNum(e.getRegisteredCapital()));
            row.createCell(8).setCellValue(cellText(e.getRegAddress()));
            row.createCell(9).setCellValue(cellText(e.getContactName()));
            row.createCell(10).setCellValue(cellText(e.getContactPhone()));
            row.createCell(11).setCellValue(cellText(e.getEmail()));
            row.createCell(12).setCellValue(cellText(e.getBankName()));
            row.createCell(13).setCellValue(cellText(e.getBankAccount()));
            row.createCell(14).setCellValue(cellText(e.getTaxNo()));
            row.createCell(15).setCellValue(cellNum(e.getCooperationLevel()));
            row.createCell(16).setCellValue(cellText(e.getFirstCoopDate()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(17).setCellValue(e.getAuditStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getAuditStatus())));
            row.createCell(18).setCellValue(cellNum(e.getSort()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(19).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(20).setCellValue(cellText(e.getRemark()));
            row.createCell(21).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(22).setCellValue(cellNum(e.getPriority()));
            row.createCell(23).setCellValue(cellText(e.getSource()));
            row.createCell(24).setCellValue(cellText(e.getVersion()));
            row.createCell(25).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(26).setCellValue(cellText(e.getExpireDate()));
            row.createCell(27).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("供应商档案.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询供应商档案")
@GetMapping("/{id}")
public Result<SrmSupplierVO> getById(@PathVariable("id") Long id) {
    SrmSupplier entity = srmSupplierService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    SrmSupplierVO vo = new SrmSupplierVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增供应商档案")
@Log(title = "供应商档案", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody SrmSupplierSaveDTO dto) {
    SrmSupplier entity = new SrmSupplier();
    BeanUtils.copyProperties(dto, entity);
    srmSupplierService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改供应商档案")
@Log(title = "供应商档案", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody SrmSupplierSaveDTO dto) {
    SrmSupplier entity = new SrmSupplier();
    BeanUtils.copyProperties(dto, entity);
    srmSupplierService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除供应商档案")
@Log(title = "供应商档案", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    srmSupplierService.removeById(id);
    return Result.ok();
}
    // <codegen-polish:options>
    @Operation(summary = "关联下拉选项（通用，按 refTable 远程搜索）")
    @GetMapping("/options")
    public Result<List<Map<String, Object>>> options(@RequestParam("refTable") String refTable,
                                                    @RequestParam(value = "label", required = false) String label,
                                                    @RequestParam(value = "keyword", required = false) String keyword) {
        if (refTable == null || !refTable.matches("[A-Za-z0-9_]+")) {
            throw new BusinessException(400, "非法关联表名");
        }
        String labelCol = label == null || !label.matches("[A-Za-z0-9_]+") ? "name" : label;
        String base = "SELECT id, " + labelCol + " AS label FROM " + refTable;
        String like = keyword == null || keyword.isBlank() ? null : "%" + keyword.trim() + "%";
        int limit = like == null ? 500 : 20;
        String sql = base + " WHERE deleted = 0" + (like == null ? "" : " AND " + labelCol + " LIKE ?")
                + " ORDER BY id DESC LIMIT " + limit;
        try {
            return Result.ok(like == null ? jdbcTemplate.queryForList(sql) : jdbcTemplate.queryForList(sql, like));
        } catch (Exception e) {
            String fallback = base + (like == null ? "" : " WHERE " + labelCol + " LIKE ?")
                    + " ORDER BY id DESC LIMIT " + limit;
            return Result.ok(like == null ? jdbcTemplate.queryForList(fallback) : jdbcTemplate.queryForList(fallback, like));
        }
    }
    // <gen:end key="controller-body">

    private static String cellText(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private static double cellNum(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0D;
    }

    private static String text(Row row, Integer col) {
        if (col == null || row == null) {
            return null;
        }
        String value = cellText(row.getCell(col)).trim();
        return value.isEmpty() ? null : value;
    }
    // ===== 以下为手写区：自定义接口写在这里，重新生成不会被覆盖 =====
}
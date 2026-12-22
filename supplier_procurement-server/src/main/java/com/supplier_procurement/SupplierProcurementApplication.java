package com.supplier_procurement;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// 基座 OpeLogMapper 在 .system 包下，业务 mapper 在 .mapper 包下，两个都要扫到
@MapperScan(markerInterface = com.baomidou.mybatisplus.core.mapper.BaseMapper.class, basePackages = {"com.supplier_procurement.mapper", "com.supplier_procurement.system"})
public class SupplierProcurementApplication {

    public static void main(String[] args) {
        SpringApplication.run(SupplierProcurementApplication.class, args);
    }
}

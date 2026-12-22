<template>
  <div class="app-container">
    <!-- <gen:begin key="vue-template"> -->
    <!-- 页头：一眼看清「我在哪个页面、这页能干什么」 -->
    <div class="page-head">
      <div class="page-head__main">
        <h2 class="page-title">采购订单</h2>
        <p class="page-desc">维护采购订单数据，可按条件筛选、编辑与导出</p>
      </div>
      <div class="page-head__meta">
        <span class="meta-pill">{{ total }} 条记录</span>
      </div>
    </div>
    <!-- 列表 -->
    <el-card shadow="never" class="table-card">
      <template #header><div class="card-header">
        <div class="card-title">
          <span class="title">采购订单</span>
          <span class="subtitle">共 {{ total }} 条</span>
        </div>
        <div class="card-actions">
          <el-button v-hasPermi="['supplier_procurement_srm_purchase_order:add']" type="primary" icon="Plus" size="small" @click="openDialog()">新增采购订单</el-button>
          <el-button icon="Download" size="small" @click="handleExport">导出</el-button>
        </div>
      </div></template>

      <el-table
        v-loading="loading"
        :data="list"
        class="data-table"
        stripe
        header-cell-class-name="table-head-cell"
        empty-text="暂无数据"
      >
        <el-table-column prop="orderNo" label="采购订单号" min-width="140" show-overflow-tooltip />
        <el-table-column prop="supplierId" label="供应商" width="110" align="right" show-overflow-tooltip  :formatter="(r)=>refText('supplierId', r.supplierId)" />
        <el-table-column prop="orgId" label="采购组织" width="124" align="right" show-overflow-tooltip  :formatter="(r)=>refText('orgId', r.orgId)" />
        <el-table-column prop="contractId" label="关联合同" width="124" align="right" show-overflow-tooltip  :formatter="(r)=>refText('contractId', r.contractId)" />
        <el-table-column prop="orderType" label="订单类型" width="130" align="right" show-overflow-tooltip  :formatter="(r)=>enumText('orderType', r.orderType)" />
        <el-table-column prop="orderDate" label="下单日期" width="120" align="center" />
        <el-table-column prop="currency" label="币种" min-width="140" show-overflow-tooltip />
        <el-table-column prop="totalAmount" label="未税金额" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="taxAmount" label="税额" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="totalWithTax" label="价税合计" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="deliveryDate" label="要求交货日期" width="124" align="center" />
        <el-table-column prop="deliveryAddress" label="交货地址" min-width="140" show-overflow-tooltip />
        <el-table-column prop="paymentTerm" label="付款条件" min-width="140" show-overflow-tooltip />
        <el-table-column prop="buyerName" label="采购员" min-width="140" show-overflow-tooltip />
        <el-table-column prop="approver" label="审批人" min-width="140" show-overflow-tooltip />
        <el-table-column prop="confirmStatus" label="供应商确认状态" min-width="138" show-overflow-tooltip
          :formatter="(row) => enumText('confirmStatus', row.confirmStatus)" />
        <el-table-column prop="supplierConfirmTime" label="供应商确认时间" width="170" align="center" show-overflow-tooltip />
        <el-table-column prop="orderStatus" label="订单状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => enumText('orderStatus', row.orderStatus)" />
        <el-table-column prop="sort" label="排序" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => enumText('status', row.status)" />
        <el-table-column prop="remark" label="备注" min-width="140" show-overflow-tooltip />
        <el-table-column prop="ownerId" label="责任人" width="110" align="right" show-overflow-tooltip :formatter="(r)=>refText('ownerId', r.ownerId)" />
        <el-table-column prop="priority" label="优先级" width="110" align="right" show-overflow-tooltip  :formatter="(r)=>enumText('priority', r.priority)" />
        <el-table-column prop="source" label="来源" min-width="140" show-overflow-tooltip />
        <el-table-column prop="version" label="版本" min-width="140" show-overflow-tooltip />
        <el-table-column prop="effectiveDate" label="生效日期" width="120" align="center" />
        <el-table-column prop="expireDate" label="失效日期" width="120" align="center" />
        <el-table-column prop="attachmentCount" label="附件数" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="updateTime" label="更新时间" width="170" align="center" />
        <el-table-column label="操作" width="216" fixed="right" align="center">
          <template #default="{ row }">
            <el-button type="text" @click="openDetail(row)">详情</el-button>
            <el-button v-hasPermi="['supplier_procurement_srm_purchase_order:edit']" type="text" @click="openDialog(row)">编辑</el-button>
            <el-button v-hasPermi="['supplier_procurement_srm_purchase_order:remove']" type="text" class="danger-btn" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        class="pagination"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        :page-sizes="[10, 20, 50]"
        :page-size="query.size"
        v-model:current-page="query.page"
        @size-change="handleSizeChange"
        @current-change="fetchList"
      />
    </el-card>

    <!-- 新增/编辑弹窗 -->
    <el-dialog :title="form.id ? '编辑采购订单' : '新增采购订单'" v-model="dialogVisible" width="760px" top="6vh" class="form-dialog">
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="20">
          <el-col :span="12">
        <el-form-item label="采购订单号" prop="orderNo">
          <el-input v-model="form.orderNo" placeholder="请输入采购订单号" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商" prop="supplierId">
          <el-select v-model="form.supplierId" clearable filterable remote style="width: 100%" placeholder="输入关键字搜索" :remote-method="kw => vvSearchRef('supplierId', 'srm_supplier', 'supplier_name', kw)" :loading="vvRefLoading['supplierId']"><el-option v-for="o in vvRefOptions['supplierId'] || []" :key="o.id" :label="o.label" :value="o.id" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="采购组织" prop="orgId">
          <el-select v-model="form.orgId" clearable filterable remote style="width: 100%" placeholder="输入关键字搜索" :remote-method="kw => vvSearchRef('orgId', 'srm_purchase_org', 'org_name', kw)" :loading="vvRefLoading['orgId']"><el-option v-for="o in vvRefOptions['orgId'] || []" :key="o.id" :label="o.label" :value="o.id" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="关联合同" prop="contractId">
          <el-select v-model="form.contractId" clearable filterable remote style="width: 100%" placeholder="输入关键字搜索" :remote-method="kw => vvSearchRef('contractId', 'srm_contract', 'contract_name', kw)" :loading="vvRefLoading['contractId']"><el-option v-for="o in vvRefOptions['contractId'] || []" :key="o.id" :label="o.label" :value="o.id" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="订单类型" prop="orderType">
          <el-select v-model="form.orderType" placeholder="请选择订单类型" clearable style="width: 100%">
            <el-option v-for="d in []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="下单日期" prop="orderDate">
          <el-date-picker v-model="form.orderDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择下单日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="币种" prop="currency">
          <el-input v-model="form.currency" placeholder="请输入币种" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="未税金额" prop="totalAmount">
          <el-input-number v-model="form.totalAmount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="税额" prop="taxAmount">
          <el-input-number v-model="form.taxAmount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="价税合计" prop="totalWithTax">
          <el-input-number v-model="form.totalWithTax" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="要求交货日期" prop="deliveryDate">
          <el-date-picker v-model="form.deliveryDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择要求交货日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="交货地址" prop="deliveryAddress">
          <el-input v-model="form.deliveryAddress" placeholder="请输入交货地址" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="付款条件" prop="paymentTerm">
          <el-input v-model="form.paymentTerm" placeholder="请输入付款条件" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="采购员" prop="buyerName">
          <el-input v-model="form.buyerName" placeholder="请输入采购员" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="审批人" prop="approver">
          <el-input v-model="form.approver" placeholder="请输入审批人" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商确认状态" prop="confirmStatus">
          <el-select v-model="form.confirmStatus" placeholder="请选择供应商确认状态" clearable style="width: 100%">
            <el-option v-for="d in enumMap.confirmStatus || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商确认时间" prop="supplierConfirmTime">
          <el-date-picker v-model="form.supplierConfirmTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择供应商确认时间" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="订单状态" prop="orderStatus">
          <el-select v-model="form.orderStatus" placeholder="请选择订单状态" clearable style="width: 100%">
            <el-option v-for="d in enumMap.orderStatus || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="排序" prop="sort">
          <el-input-number v-model="form.sort" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态" clearable style="width: 100%">
            <el-option v-for="d in enumMap.status || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="责任人" prop="ownerId">
          <el-select v-model="form.ownerId" clearable filterable remote style="width: 100%" placeholder="输入关键字搜索" :remote-method="kw => vvSearchRef('ownerId', 'srm_buyer', 'buyer_name', kw)" :loading="vvRefLoading['ownerId']"><el-option v-for="o in vvRefOptions['ownerId'] || []" :key="o.id" :label="o.label" :value="o.id" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="优先级" prop="priority">
          <el-select v-model="form.priority" clearable filterable style="width: 100%" placeholder="请选择"><el-option v-for="d in enumMap.priority || []" :key="d.value" :label="d.label" :value="d.value" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="来源" prop="source">
          <el-input v-model="form.source" placeholder="请输入来源" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="版本" prop="version">
          <el-input v-model="form.version" placeholder="请输入版本" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="生效日期" prop="effectiveDate">
          <el-date-picker v-model="form.effectiveDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择生效日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="失效日期" prop="expireDate">
          <el-date-picker v-model="form.expireDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择失效日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="附件数" prop="attachmentCount">
          <el-input-number v-model="form.attachmentCount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
        </el-row>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>

    <!-- 详情抽屉（只读）。主子表：宽抽屉 + el-tabs，tab1 主表字段，tab2..N 每张明细一张只读表；
         数据复用 /with-children 一次拉全，不逐 tab 发请求 -->
    <el-drawer title="采购订单详情" v-model="detailVisible" size="420px">
      <div class="detail-body">
        <div class="detail-row">
          <span class="detail-label">采购订单号</span>
          <span class="detail-value">{{ detail.orderNo }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商</span>
          <span class="detail-value">{{ refText('supplierId', detail.supplierId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">采购组织</span>
          <span class="detail-value">{{ refText('orgId', detail.orgId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">关联合同</span>
          <span class="detail-value">{{ refText('contractId', detail.contractId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">订单类型</span>
          <span class="detail-value">{{ enumText('orderType', detail.orderType) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">下单日期</span>
          <span class="detail-value">{{ detail.orderDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">币种</span>
          <span class="detail-value">{{ detail.currency }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">未税金额</span>
          <span class="detail-value">{{ detail.totalAmount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">税额</span>
          <span class="detail-value">{{ detail.taxAmount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">价税合计</span>
          <span class="detail-value">{{ detail.totalWithTax }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">要求交货日期</span>
          <span class="detail-value">{{ detail.deliveryDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">交货地址</span>
          <span class="detail-value">{{ detail.deliveryAddress }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">付款条件</span>
          <span class="detail-value">{{ detail.paymentTerm }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">采购员</span>
          <span class="detail-value">{{ detail.buyerName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">审批人</span>
          <span class="detail-value">{{ detail.approver }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商确认状态</span>
          <span class="detail-value">{{ enumText('confirmStatus', detail.confirmStatus) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商确认时间</span>
          <span class="detail-value">{{ detail.supplierConfirmTime }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">订单状态</span>
          <span class="detail-value">{{ enumText('orderStatus', detail.orderStatus) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">排序</span>
          <span class="detail-value">{{ detail.sort }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">状态</span>
          <span class="detail-value">{{ enumText('status', detail.status) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">备注</span>
          <span class="detail-value">{{ detail.remark }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">责任人</span>
          <span class="detail-value">{{ refText('ownerId', detail.ownerId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">优先级</span>
          <span class="detail-value">{{ enumText('priority', detail.priority) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">来源</span>
          <span class="detail-value">{{ detail.source }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">版本</span>
          <span class="detail-value">{{ detail.version }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">生效日期</span>
          <span class="detail-value">{{ detail.effectiveDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">失效日期</span>
          <span class="detail-value">{{ detail.expireDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">附件数</span>
          <span class="detail-value">{{ detail.attachmentCount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">创建时间</span>
          <span class="detail-value">{{ detail.createTime }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">更新时间</span>
          <span class="detail-value">{{ detail.updateTime }}</span>
        </div>
      </div>
    </el-drawer>

    <!-- <gen:end key="vue-template"> -->
  </div>
</template>

<script>
import {
  getSrmPurchaseOrderList,
  exportSrmPurchaseOrder,
  createSrmPurchaseOrder,
  updateSrmPurchaseOrder,
  deleteSrmPurchaseOrder
} from '@/api/srm_purchase_order'
// 字典兜底、唯一性查重、导入失败明细下载都直接用通用 request，不依赖宿主是否提供专用 api 模块
import request from '@/utils/request'

const defaultForm = () => ({
  id: undefined,
  orderNo: '',
  supplierId: undefined,
  orgId: undefined,
  contractId: undefined,
  orderType: '',
  orderDate: undefined,
  currency: '',
  totalAmount: undefined,
  taxAmount: undefined,
  totalWithTax: undefined,
  deliveryDate: undefined,
  deliveryAddress: '',
  paymentTerm: '',
  buyerName: '',
  approver: '',
  confirmStatus: '',
  supplierConfirmTime: undefined,
  orderStatus: '',
  sort: undefined,
  status: '',
  remark: '',
  ownerId: undefined,
  priority: undefined,
  source: '',
  version: '',
  effectiveDate: undefined,
  expireDate: undefined,
  attachmentCount: undefined,
})

export default {
  name: 'SrmPurchaseOrder',
  data() {
    return {
      // <gen:begin key="vue-data">
      loading: false,
      list: [],
      total: 0,
      query: { page: 1, size: 10 },
      dialogVisible: false,
      submitting: false,
      detailVisible: false,
      detail: {},
      dicts: { sys_status: [] },
      // <codegen-polish:data>
      enumMap: {
        confirmStatus: [{ value: 0, label: '待确认' }, { value: 1, label: '已确认' }, { value: 2, label: '已拒绝' }, { value: 3, label: '部分确认' }],
        orderStatus: [{ value: 0, label: '草稿' }, { value: 1, label: '待确认' }, { value: 2, label: '已确认' }, { value: 3, label: '执行中' }, { value: 4, label: '已完成' }, { value: 5, label: '已取消' }],
        orderType: [{ value: 1, label: '标准订单' }, { value: 2, label: '一揽子订单' }, { value: 3, label: '紧急订单' }, { value: 4, label: '委外订单' }],
        priority: [{ value: 0, label: '低' }, { value: 1, label: '中' }, { value: 2, label: '高' }, { value: 3, label: '紧急' }],
        status: [{ value: 0, label: '停用' }, { value: 1, label: '正常' }]
      },
      vvRefOptions: {},
      vvRefLoading: {},
      // </codegen-polish:data>

      rules: {
        orderNo: [{ max: 64, message: '采购订单号长度不能超过64个字符', trigger: 'blur' }],
        currency: [{ max: 16, message: '币种长度不能超过16个字符', trigger: 'blur' }],
        deliveryAddress: [{ max: 255, message: '交货地址长度不能超过255个字符', trigger: 'blur' }],
        paymentTerm: [{ max: 64, message: '付款条件长度不能超过64个字符', trigger: 'blur' }],
        buyerName: [{ max: 64, message: '采购员长度不能超过64个字符', trigger: 'blur' }],
        approver: [{ max: 64, message: '审批人长度不能超过64个字符', trigger: 'blur' }],
        remark: [{ max: 512, message: '备注长度不能超过512个字符', trigger: 'blur' }],
        source: [{ max: 64, message: '来源长度不能超过64个字符', trigger: 'blur' }],
        version: [{ max: 32, message: '版本长度不能超过32个字符', trigger: 'blur' }],
      },
      form: defaultForm()
      // <gen:end key="vue-data">
    }
  },
  created() {
    if (this.vvLoadRefs) this.vvLoadRefs()
    this.loadDicts()
    this.fetchList()
  },
  methods: {
    // <gen:begin key="vue-methods">
    async loadDicts() {
      const codes = ['sys_status']
      await Promise.all(codes.map(async code => {
        try {
          // 直接走通用 request，不依赖宿主工程是否提供 @/api/dict；
          // 宿主没有字典接口时这里会抛错，下面 catch 把选项降级为空数组，页面照常可用
          const res = await request({ url: '/api/demo/system/dict/data/type/' + code, method: 'get' })
          this.dicts[code] = (res && res.data) || []
        } catch (e) {
          this.dicts[code] = []
        }
      }))
    },
    dictText(code, value) {
      const hit = (this.dicts[code] || []).find(d => String(d.value) === String(value))
      return hit ? hit.label : (value === undefined || value === null ? '' : value)
    },
    async fetchList() {
      this.loading = true
      try {
        const res = await getSrmPurchaseOrderList(this.query)
        // api 层 getSrmPurchaseOrderList 以 toPageData 包装：data 里是 {list,total}，不是 MP 原始 {records,total}
        this.list = res.data.list || res.data.records || []
        this.total = res.data.total || 0
      } catch (e) {
        this.list = []
        this.total = 0
      } finally {
        this.loading = false
      }
    },
    handleSearch() {
      this.query.page = 1
      this.fetchList()
    },
    handleReset() {
      this.query = { page: 1, size: this.query.size }
      this.fetchList()
    },
    handleSizeChange(size) {
      this.query.size = size
      this.query.page = 1
      this.fetchList()
    },
    openDetail(row) {
      this.detail = row || {}
      this.detailVisible = true
    },
    openDialog(row) {
      this.form = row ? { ...defaultForm(), ...row } : defaultForm()
      this.dialogVisible = true
      this.$nextTick(() => {
        if (this.$refs.form) this.$refs.form.clearValidate()
      })
    },
    async submitForm() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.submitting = true
      try {
        if (this.form.id) {
          await updateSrmPurchaseOrder(this.form.id, this.form)
        } else {
          await createSrmPurchaseOrder(this.form)
        }
        this.$message.success(this.form.id ? '更新成功' : '创建成功')
        this.dialogVisible = false
        this.fetchList()
      } catch (e) {
        // 拦截器已提示；V9.17 唯一冲突(400)时按 data.field 把红字落到对应表单项，弹窗不关

      } finally {
        this.submitting = false
      }
    },
    handleDelete(row) {
      this.$confirm(`确定删除该采购订单吗？`, '提示', { type: 'warning' })
        .then(async () => {
          await deleteSrmPurchaseOrder(row.id)
          this.$message.success('删除成功')
          if (this.list.length === 1 && this.query.page > 1) this.query.page--
          this.fetchList()
        })
        .catch(() => {})
    },
    async handleExport() {
      try {
        const res = await exportSrmPurchaseOrder(this.query)
        const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
        const url = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = url
        a.download = '采购订单.xlsx'
        a.click()
        window.URL.revokeObjectURL(url)
      } catch (e) { /* 拦截器已提示 */ }
    },

    // <codegen-polish:methods>
    enumText(field, value) {
  const list = (this.enumMap && this.enumMap[field]) || []
  const hit = list.find(d => String(d.value) === String(value))
  return hit ? hit.label : (value === undefined || value === null ? '' : value)
},
    async vvSearchRef(field, refTable, label, keyword) {
  // Vue3 没有 this.$set：对象新增属性直接赋值即可响应
  this.vvRefLoading[field] = true
  try {
    const res = await request({ url: '/' + this.$options.name.replace(/([a-z0-9])([A-Z])/g, '$1_$2').toLowerCase() + '/options', method: 'get', params: { refTable, label, keyword: keyword || '' } })
    this.vvRefOptions[field] = (res && res.data) || []
  } catch (e) {
    this.vvRefOptions[field] = []
  } finally {
    this.vvRefLoading[field] = false
  }
},
    refText(field, value) {
  if (value === undefined || value === null || value === '') return ''
  const hit = (this.vvRefOptions[field] || []).find(o => String(o.id) === String(value))
  return hit ? hit.label : String(value)
},
    vvLoadRefs() {
  const all = {ownerId: ['srm_buyer', 'buyer_name'], supplierId: ['srm_supplier', 'supplier_name'], contractId: ['srm_contract', 'contract_name'], orgId: ['srm_purchase_org', 'org_name']}
  Object.keys(all).forEach(f => this.vvSearchRef(f, all[f][0], all[f][1], ''))
},
    // </codegen-polish:methods>
    // <gen:end key="vue-methods">
    // ===== 以下为手写区：自定义方法写在这里，重新生成不会被覆盖 =====
  }
}
</script>

<style scoped>
/* <gen:begin key="vue-style"> */
/* ===== 语义变量：全局 :global(:root) 兜底 teleport 弹窗，组件根再定义一次保证 scoped 生效 ===== */
:global(:root){
  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

.app-container {
  padding: 0;
  background: transparent;

  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

/* ===== 页头 ===== */
.page-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 14px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--app-border);
}

.page-title {
  margin: 0;
  font-size: 21px;
  font-weight: 700;
  color: var(--app-text);
  letter-spacing: 0.2px;
}

.page-desc {
  margin: 6px 0 0;
  font-size: 12px;
  color: var(--app-text-secondary);
}

.page-head__meta {
  display: flex;
  align-items: center;
  gap: 8px;
  padding-top: 4px;
}

.meta-pill {
  padding: 3px 10px;
  border: 1px solid var(--app-border);
  border-radius: 4px;
  background: transparent;
  color: var(--app-primary);
  font-family: var(--app-mono);
  font-size: 12px;
  font-weight: 500;
}

/* ===== 卡片：去阴影，1px 边框建层级 ===== */
.filter-card,
.table-card {
  border: 1px solid var(--app-border);
  border-radius: 6px;
  box-shadow: none;
}

.filter-card {
  margin-bottom: 14px;
}

.filter-card :deep(.el-card__body) {
  padding: 16px 18px 2px;
}

.filter-card :deep(.el-form-item) {
  margin-right: 16px;
  margin-bottom: 14px;
}

.filter-card :deep(.el-form-item__label) {
  color: var(--app-text-secondary);
  font-size: 13px;
}

.table-card :deep(.el-card__header) {
  padding: 12px 18px;
  border-bottom: 1px solid var(--app-border);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-title {
  display: flex;
  align-items: baseline;
}

.card-title .title {
  font-size: 15px;
  font-weight: 700;
  color: var(--app-text);
}

.card-title .subtitle {
  margin-left: 10px;
  font-size: 12px;
  color: var(--app-text-placeholder);
}

.card-actions :deep(.el-button + .el-button) {
  margin-left: 8px;
}

/* ===== 表格 ===== */
.data-table :deep(.table-head-cell) {
  background: var(--app-bg-hover) !important;
  color: var(--app-text-secondary);
  font-weight: 600;
}

.data-table :deep(td) {
  padding: 10px 0;
}

.data-table :deep(.el-table__row:hover > td) {
  background: var(--app-bg-hover);
}

/* 状态标签：色点 + 文字 + 边框三重编码，色点跟随 currentColor */
.data-table :deep(.el-tag) {
  border-radius: 3px;
  border: 1px solid currentColor;
}

.data-table :deep(.el-tag::before) {
  content: '';
  display: inline-block;
  width: 6px;
  height: 6px;
  margin-right: 5px;
  border-radius: 50%;
  background: currentColor;
  vertical-align: 1px;
}

/* 数据列等宽：ID/数字/日期 */
.data-table :deep(.cell) {
  font-variant-numeric: tabular-nums;
}

.data-table :deep(.el-button--text) {
  padding: 3px 6px;
  color: var(--app-primary);
  font-weight: 400;
}

/* ===== 分页：细边框，选中态实心 ===== */
.pagination {
  margin-top: 16px;
  text-align: right;
}

.pagination :deep(.el-pager li) {
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-family: var(--app-mono);
}

.pagination :deep(.el-pager li.is-active) {
  border-color: var(--app-primary);
  color: var(--app-primary);
}

.danger-btn {
  color: var(--app-danger);
}

/* ===== 子表 / 详情 / 导入 ===== */
.child-bar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.child-tip {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.import-summary {
  margin-bottom: 8px;
}

.import-tpl-tip {
  margin-bottom: 10px;
  padding: 8px 12px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-size: 12px;
  line-height: 1.7;
  color: var(--app-text-secondary);
}

.import-summary .ok {
  color: var(--app-success);
}

.import-summary .bad {
  color: var(--app-danger);
}

.import-fail-box {
  max-height: 200px;
  overflow: auto;
  padding: 8px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
}

.import-fail-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
  font-weight: 600;
}

.import-fail {
  color: var(--app-danger);
  font-size: 12px;
  line-height: 20px;
}

.import-fail-more {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.child-table {
  margin-bottom: 8px;
}

.detail-body {
  padding: 0 20px;
}

.detail-row {
  display: flex;
  padding: 8px 0;
  border-bottom: 1px solid var(--app-border);
  font-size: 13px;
}

.detail-label {
  width: 110px;
  color: var(--app-text-secondary);
  flex-shrink: 0;
}

.detail-value {
  color: var(--app-text);
  word-break: break-all;
}

.import-result {
  margin-top: 12px;
  font-size: 13px;
}

</style>
<!-- <gen:end key="vue-style"> -->
<template>
  <div class="app-container">
    <!-- <gen:begin key="vue-template"> -->
    <!-- 页头：一眼看清「我在哪个页面、这页能干什么」 -->
    <div class="page-head">
      <div class="page-head__main">
        <h2 class="page-title">采购合同</h2>
        <p class="page-desc">维护采购合同数据，可按条件筛选、编辑与导出</p>
      </div>
      <div class="page-head__meta">
        <span class="meta-pill">{{ total }} 条记录</span>
      </div>
    </div>
    <!-- 列表 -->
    <el-card shadow="never" class="table-card">
      <template #header><div class="card-header">
        <div class="card-title">
          <span class="title">采购合同</span>
          <span class="subtitle">共 {{ total }} 条</span>
        </div>
        <div class="card-actions">
          <el-button v-hasPermi="['supplier_procurement_srm_contract:add']" type="primary" icon="Plus" size="small" @click="openDialog()">新增采购合同</el-button>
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
        <el-table-column prop="contractNo" label="合同" min-width="140" show-overflow-tooltip />
        <el-table-column prop="contractName" label="合同名称" min-width="140" show-overflow-tooltip />
        <el-table-column prop="supplierId" label="供应商" width="110" align="right" show-overflow-tooltip  :formatter="(r)=>refText('supplierId', r.supplierId)" />
        <el-table-column prop="contractType" label="合同类型" width="130" align="right" show-overflow-tooltip  :formatter="(r)=>enumText('contractType', r.contractType)" />
        <el-table-column prop="contractAmount" label="合同金额" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="taxRate" label="税率" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="signDate" label="签订日期" width="120" align="center" />
        <el-table-column prop="startDate" label="生效日期" width="120" align="center" />
        <el-table-column prop="endDate" label="到期日期" width="120" align="center" />
        <el-table-column prop="paymentTerm" label="付款条件" min-width="140" show-overflow-tooltip />
        <el-table-column prop="deliveryPlace" label="交货地点" min-width="140" show-overflow-tooltip />
        <el-table-column prop="ownerName" label="合同负责人" min-width="140" show-overflow-tooltip />
        <el-table-column prop="signStatus" label="签订状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => enumText('signStatus', row.signStatus)" />
        <el-table-column prop="contractStatus" label="履约状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => enumText('contractStatus', row.contractStatus)" />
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
            <el-button v-hasPermi="['supplier_procurement_srm_contract:edit']" type="text" @click="openDialog(row)">编辑</el-button>
            <el-button v-hasPermi="['supplier_procurement_srm_contract:remove']" type="text" class="danger-btn" @click="handleDelete(row)">删除</el-button>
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
    <el-dialog :title="form.id ? '编辑采购合同' : '新增采购合同'" v-model="dialogVisible" width="760px" top="6vh" class="form-dialog">
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="20">
          <el-col :span="12">
        <el-form-item label="合同" prop="contractNo">
          <el-input v-model="form.contractNo" placeholder="请输入合同" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="合同名称" prop="contractName">
          <el-input v-model="form.contractName" placeholder="请输入合同名称" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商" prop="supplierId">
          <el-select v-model="form.supplierId" clearable filterable remote style="width: 100%" placeholder="输入关键字搜索" :remote-method="kw => vvSearchRef('supplierId', 'srm_supplier', 'supplier_name', kw)" :loading="vvRefLoading['supplierId']"><el-option v-for="o in vvRefOptions['supplierId'] || []" :key="o.id" :label="o.label" :value="o.id" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="合同类型" prop="contractType">
          <el-select v-model="form.contractType" placeholder="请选择合同类型" clearable style="width: 100%">
            <el-option v-for="d in []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="合同金额" prop="contractAmount">
          <el-input-number v-model="form.contractAmount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="税率" prop="taxRate">
          <el-input-number v-model="form.taxRate" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="签订日期" prop="signDate">
          <el-date-picker v-model="form.signDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择签订日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="生效日期" prop="startDate">
          <el-date-picker v-model="form.startDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择生效日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="到期日期" prop="endDate">
          <el-date-picker v-model="form.endDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择到期日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="付款条件" prop="paymentTerm">
          <el-input v-model="form.paymentTerm" placeholder="请输入付款条件" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="交货地点" prop="deliveryPlace">
          <el-input v-model="form.deliveryPlace" placeholder="请输入交货地点" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="合同负责人" prop="ownerName">
          <el-input v-model="form.ownerName" placeholder="请输入合同负责人" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="签订状态" prop="signStatus">
          <el-select v-model="form.signStatus" placeholder="请选择签订状态" clearable style="width: 100%">
            <el-option v-for="d in enumMap.signStatus || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="履约状态" prop="contractStatus">
          <el-select v-model="form.contractStatus" placeholder="请选择履约状态" clearable style="width: 100%">
            <el-option v-for="d in enumMap.contractStatus || []" :key="d.value" :label="d.label" :value="d.value" />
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
    <el-drawer title="采购合同详情" v-model="detailVisible" size="420px">
      <div class="detail-body">
        <div class="detail-row">
          <span class="detail-label">合同</span>
          <span class="detail-value">{{ detail.contractNo }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">合同名称</span>
          <span class="detail-value">{{ detail.contractName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商</span>
          <span class="detail-value">{{ refText('supplierId', detail.supplierId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">合同类型</span>
          <span class="detail-value">{{ enumText('contractType', detail.contractType) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">合同金额</span>
          <span class="detail-value">{{ detail.contractAmount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">税率</span>
          <span class="detail-value">{{ detail.taxRate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">签订日期</span>
          <span class="detail-value">{{ detail.signDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">生效日期</span>
          <span class="detail-value">{{ detail.startDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">到期日期</span>
          <span class="detail-value">{{ detail.endDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">付款条件</span>
          <span class="detail-value">{{ detail.paymentTerm }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">交货地点</span>
          <span class="detail-value">{{ detail.deliveryPlace }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">合同负责人</span>
          <span class="detail-value">{{ detail.ownerName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">签订状态</span>
          <span class="detail-value">{{ enumText('signStatus', detail.signStatus) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">履约状态</span>
          <span class="detail-value">{{ enumText('contractStatus', detail.contractStatus) }}</span>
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
  getSrmContractList,
  exportSrmContract,
  createSrmContract,
  updateSrmContract,
  deleteSrmContract
} from '@/api/srm_contract'
// 字典兜底、唯一性查重、导入失败明细下载都直接用通用 request，不依赖宿主是否提供专用 api 模块
import request from '@/utils/request'

const defaultForm = () => ({
  id: undefined,
  contractNo: '',
  contractName: '',
  supplierId: undefined,
  contractType: '',
  contractAmount: undefined,
  taxRate: undefined,
  signDate: undefined,
  startDate: undefined,
  endDate: undefined,
  paymentTerm: '',
  deliveryPlace: '',
  ownerName: '',
  signStatus: '',
  contractStatus: '',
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
  name: 'SrmContract',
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
        contractStatus: [{ value: 0, label: '待生效' }, { value: 1, label: '履约中' }, { value: 2, label: '已完成' }, { value: 3, label: '已终止' }],
        contractType: [{ value: 1, label: '采购合同' }, { value: 2, label: '年度合同' }, { value: 3, label: '框架合同' }, { value: 4, label: '补充协议' }],
        priority: [{ value: 0, label: '低' }, { value: 1, label: '中' }, { value: 2, label: '高' }, { value: 3, label: '紧急' }],
        signStatus: [{ value: 0, label: '待签订' }, { value: 1, label: '已签订' }, { value: 2, label: '已作废' }],
        status: [{ value: 0, label: '停用' }, { value: 1, label: '正常' }]
      },
      vvRefOptions: {},
      vvRefLoading: {},
      // </codegen-polish:data>

      rules: {
        contractNo: [{ max: 64, message: '合同编号长度不能超过64个字符', trigger: 'blur' }],
        contractName: [{ max: 128, message: '合同名称长度不能超过128个字符', trigger: 'blur' }],
        paymentTerm: [{ max: 64, message: '付款条件长度不能超过64个字符', trigger: 'blur' }],
        deliveryPlace: [{ max: 128, message: '交货地点长度不能超过128个字符', trigger: 'blur' }],
        ownerName: [{ max: 64, message: '合同负责人长度不能超过64个字符', trigger: 'blur' }],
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
        const res = await getSrmContractList(this.query)
        // api 层 getSrmContractList 以 toPageData 包装：data 里是 {list,total}，不是 MP 原始 {records,total}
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
          await updateSrmContract(this.form.id, this.form)
        } else {
          await createSrmContract(this.form)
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
      this.$confirm(`确定删除该采购合同吗？`, '提示', { type: 'warning' })
        .then(async () => {
          await deleteSrmContract(row.id)
          this.$message.success('删除成功')
          if (this.list.length === 1 && this.query.page > 1) this.query.page--
          this.fetchList()
        })
        .catch(() => {})
    },
    async handleExport() {
      try {
        const res = await exportSrmContract(this.query)
        const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
        const url = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = url
        a.download = '采购合同.xlsx'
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
  const all = {ownerId: ['srm_buyer', 'buyer_name'], supplierId: ['srm_supplier', 'supplier_name']}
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
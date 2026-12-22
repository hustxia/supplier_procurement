<template>
  <div class="home">
    <!-- 品牌欢迎横幅 -->
    <div class="welcome-banner">
      <div class="banner-left">
        <img src="/logo.svg" alt="云链智采" class="banner-logo" />
        <div>
          <div class="banner-title">云链智采 · 供应商协同采购工作台</div>
          <div class="banner-sub">CloudChain SRM ｜ 贯通寻源、订单、质检、结算与绩效的全链路协同平台</div>
        </div>
      </div>
      <div class="banner-right">
        <span class="banner-chip"><el-icon><Connection /></el-icon> 14 个业务域</span>
        <span class="banner-chip"><el-icon><DataLine /></el-icon> 185 项功能</span>
        <span class="banner-chip"><el-icon><User /></el-icon> {{ userName }}</span>
      </div>
    </div>

    <!-- 核心指标 -->
    <div class="section-head">
      <span class="section-bar"></span>
      <h3>核心业务概览</h3>
      <span class="section-hint">实时统计 · 数据源自业务台账</span>
    </div>
    <div class="kpi-grid">
      <div v-for="k in kpis" :key="k.table" class="kpi-card" @click="go(k.path)">
        <div class="kpi-top">
          <div class="kpi-icon" :style="{ background: k.bg, color: k.color }">
            <el-icon><component :is="k.icon" /></el-icon>
          </div>
          <span class="kpi-tag">{{ k.tag }}</span>
        </div>
        <div class="kpi-value">{{ k.count == null ? '—' : k.count }}</div>
        <div class="kpi-label">{{ k.label }}</div>
        <div class="kpi-link">进入台账 <el-icon><ArrowRight /></el-icon></div>
      </div>
    </div>

    <!-- 业务闭环 -->
    <div class="section-head">
      <span class="section-bar"></span>
      <h3>采购协同闭环</h3>
      <span class="section-hint">从需求到付款，全过程留痕可控</span>
    </div>
    <div class="flow-card">
      <div v-for="(step, i) in flow" :key="step.title" class="flow-step" @click="go(step.path)">
        <div class="flow-num">{{ String(i + 1).padStart(2, '0') }}</div>
        <div class="flow-title">{{ step.title }}</div>
        <div class="flow-desc">{{ step.desc }}</div>
      </div>
    </div>

    <!-- 业务域导航 -->
    <div class="section-head">
      <span class="section-bar"></span>
      <h3>业务域快捷导航</h3>
      <span class="section-hint">点击直达对应业务域</span>
    </div>
    <div class="domain-grid">
      <div v-for="d in domains" :key="d.title" class="domain-card" @click="go(d.path)">
        <div class="domain-icon"><el-icon><component :is="d.icon" /></el-icon></div>
        <div class="domain-info">
          <div class="domain-title">{{ d.title }}</div>
          <div class="domain-count">{{ d.count }} 个功能页面</div>
        </div>
        <el-icon class="domain-arrow"><ArrowRight /></el-icon>
      </div>
    </div>
  </div>
</template>

<script>
import request, { toPageData } from '@/utils/request'
import genRoutes from '@/router/gen-routes'

const ICONS = ['OfficeBuilding', 'House', 'Location', 'User', 'Connection', 'DataAnalysis',
  'Flag', 'Document', 'ChatDotRound', 'Wallet', 'Tree', 'Setting']

// gen-routes.js 为三级结构：系统壳 -> 14 个业务域 -> 页面
const SYS = (genRoutes || [])[0]
const GROUPS = SYS && SYS.children ? SYS.children : (genRoutes || [])
const BASE_PATH = SYS && SYS.path ? SYS.path : ''

// 由路由表反查业务表对应页面路径，避免硬编码分组 code
function pathOf(table) {
  for (const g of GROUPS) {
    for (const c of (g.children || [])) {
      if (c.path && c.path.indexOf(table + '/list') === 0) {
        return BASE_PATH + '/' + g.path + '/' + c.path
      }
    }
  }
  return '/home'
}

export default {
  name: 'Home',
  data() {
    return {
      userName: localStorage.getItem('username') || '管理员',
      kpis: [
        { label: '供应商档案', tag: '准入管理', table: 'srm_supplier', icon: 'OfficeBuilding', color: '#0f5ba8', bg: '#e8f3fd', count: null },
        { label: '物料主数据', tag: '基础数据', table: 'srm_material', icon: 'Box', color: '#0fb5a4', bg: '#e6f9f6', count: null },
        { label: '采购订单', tag: '订单协同', table: 'srm_purchase_order', icon: 'Document', color: '#2563eb', bg: '#ebf2ff', count: null },
        { label: '到货通知', tag: '收货质检', table: 'srm_arrival_notice', icon: 'Van', color: '#d97706', bg: '#fef5e7', count: null },
        { label: '采购合同', tag: '合同管理', table: 'srm_contract', icon: 'Tickets', color: '#7c3aed', bg: '#f3edff', count: null },
        { label: '供应商发票', tag: '财务结算', table: 'srm_invoice', icon: 'Wallet', color: '#0d9488', bg: '#e6f8f5', count: null },
        { label: '质量异常', tag: '质量协同', table: 'srm_quality_issue', icon: 'WarningFilled', color: '#dc2626', bg: '#fdecec', count: null },
        { label: '风险登记', tag: '合规风控', table: 'srm_risk_register', icon: 'CircleCheck', color: '#475569', bg: '#eef2f7', count: null }
      ].map(k => ({ ...k, path: pathOf(k.table) })),
      flow: [
        { title: '需求计划', desc: '物料需求与预算统筹', table: 'srm_demand_plan' },
        { title: '寻源比价', desc: '询价、报价与定标', table: 'srm_rfq' },
        { title: '订单协同', desc: '发货排程与交期跟踪', table: 'srm_purchase_order' },
        { title: '收货质检', desc: '到货、检验与不合格处置', table: 'srm_receipt' },
        { title: '合同结算', desc: '发票、对账与付款', table: 'srm_settlement' },
        { title: '绩效改进', desc: '评分、排名与风险闭环', table: 'srm_eval_result' }
      ].map(s => ({ ...s, path: pathOf(s.table) }))
    }
  },
  computed: {
    domains() {
      return GROUPS.map((g, i) => {
        const first = (g.children || []).find(c => typeof c.component === 'function')
        return {
          title: (g.meta && g.meta.title) || g.name,
          count: (g.children || []).filter(c => typeof c.component === 'function').length,
          icon: ICONS[i % ICONS.length],
          path: first ? BASE_PATH + '/' + g.path + '/' + first.path : '/home'
        }
      })
    }
  },
  created() {
    this.loadKpis()
  },
  methods: {
    async loadKpis() {
      await Promise.all(this.kpis.map(async k => {
        try {
          const res = await request.post('/' + k.table + '/page', { pageNum: 1, pageSize: 1 })
          k.count = toPageData(res).data.total
        } catch (e) {
          k.count = '—'
        }
      }))
    },
    go(path) {
      if (path) this.$router.push(path)
    }
  }
}
</script>

<style scoped>
.home { padding: 2px 0 20px; }
.welcome-banner {
  display: flex; align-items: center; justify-content: space-between; gap: 20px;
  padding: 24px 28px; border-radius: 12px; color: #fff;
  background: linear-gradient(115deg, #0a315d 0%, #0f5ba8 58%, #1285b8 100%);
  box-shadow: 0 6px 20px rgba(15, 91, 168, 0.18); position: relative; overflow: hidden;
}
.welcome-banner::after {
  content: ''; position: absolute; right: -60px; top: -90px; width: 280px; height: 280px;
  border-radius: 50%; background: rgba(109, 240, 222, 0.16); filter: blur(20px);
}
.banner-left { display: flex; align-items: center; gap: 16px; position: relative; z-index: 1; }
.banner-logo { width: 50px; height: 50px; }
.banner-title { font-size: 21px; font-weight: 700; letter-spacing: 1px; }
.banner-sub { font-size: 12.5px; color: rgba(226, 243, 255, .82); margin-top: 5px; }
.banner-right { display: flex; gap: 9px; position: relative; z-index: 1; flex-wrap: wrap; }
.banner-chip {
  display: inline-flex; align-items: center; gap: 5px; padding: 6px 12px; border-radius: 20px;
  background: rgba(255,255,255,.13); border: 1px solid rgba(255,255,255,.2); font-size: 12px; white-space: nowrap;
}
.section-head { display: flex; align-items: center; gap: 10px; margin: 24px 0 14px; }
.section-bar { width: 4px; height: 17px; border-radius: 3px; background: linear-gradient(180deg, #0f5ba8, #0fb5a4); }
.section-head h3 { margin: 0; font-size: 16px; font-weight: 650; color: #17324f; }
.section-hint { font-size: 12px; color: #8b9cb2; margin-left: 4px; }

.kpi-grid { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 14px; }
.kpi-card {
  background: #fff; border: 1px solid #e3ebf4; border-radius: 10px; padding: 16px 18px;
  cursor: pointer; transition: transform .16s ease, box-shadow .16s ease, border-color .16s ease;
}
.kpi-card:hover { transform: translateY(-2px); border-color: #b9d5f0; box-shadow: 0 8px 22px rgba(15, 62, 112, .09); }
.kpi-top { display: flex; align-items: center; justify-content: space-between; }
.kpi-icon { width: 36px; height: 36px; border-radius: 9px; display: flex; align-items: center; justify-content: center; font-size: 18px; }
.kpi-tag { font-size: 11px; color: #8395ac; background: #f3f7fb; padding: 3px 9px; border-radius: 10px; }
.kpi-value { font-size: 28px; font-weight: 700; color: #17324f; margin: 10px 0 2px; font-variant-numeric: tabular-nums; }
.kpi-label { font-size: 13px; font-weight: 600; color: #43556d; }
.kpi-link { font-size: 11.5px; color: #0f5ba8; margin-top: 8px; display: flex; align-items: center; gap: 3px; }

.flow-card {
  display: grid; grid-template-columns: repeat(6, minmax(0, 1fr)); gap: 10px;
  background: #fff; border: 1px solid #e3ebf4; border-radius: 10px; padding: 18px;
}
.flow-step { padding: 12px; border-radius: 8px; background: #f7fbff; border: 1px solid #e8f1fa; cursor: pointer; transition: all .16s; }
.flow-step:hover { background: #eaf4fd; border-color: #b7d6f2; }
.flow-num { font-size: 11px; font-weight: 700; color: #0fb5a4; letter-spacing: 1px; }
.flow-title { font-size: 14px; font-weight: 650; color: #17324f; margin: 6px 0 4px; }
.flow-desc { font-size: 11.5px; color: #8294aa; line-height: 1.5; }

.domain-grid { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 12px; }
.domain-card {
  display: flex; align-items: center; gap: 11px; padding: 14px 15px;
  background: #fff; border: 1px solid #e3ebf4; border-radius: 10px; cursor: pointer;
  transition: all .16s ease;
}
.domain-card:hover { border-color: #9ec6ea; box-shadow: 0 6px 16px rgba(15, 62, 112, .08); }
.domain-icon {
  width: 36px; height: 36px; flex: 0 0 36px; border-radius: 9px;
  background: linear-gradient(135deg, #eaf4fd, #e6f9f6); color: #0f5ba8;
  display: flex; align-items: center; justify-content: center; font-size: 17px;
}
.domain-info { flex: 1; min-width: 0; }
.domain-title { font-size: 13.5px; font-weight: 600; color: #1f3550; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
.domain-count { font-size: 11.5px; color: #8b9cb2; margin-top: 2px; }
.domain-arrow { font-size: 12px; color: #a8bacd; }

@media (max-width: 1280px) {
  .kpi-grid, .domain-grid { grid-template-columns: repeat(2, minmax(0, 1fr)); }
  .flow-card { grid-template-columns: repeat(3, minmax(0, 1fr)); }
}
</style>

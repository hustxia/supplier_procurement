<template>
  <div class="login-shell">
    <!-- 左侧品牌视觉区 -->
    <section class="login-hero">
      <div class="hero-grid"></div>
      <div class="hero-glow glow-a"></div>
      <div class="hero-glow glow-b"></div>
      <div class="hero-inner">
        <div class="hero-brand">
          <img src="/logo.svg" alt="云链智采" class="hero-logo" />
          <div>
            <div class="hero-name">云链智采</div>
            <div class="hero-en">CLOUDCHAIN SRM</div>
          </div>
        </div>

        <div class="hero-copy">
          <div class="hero-badge">供应商协同采购管理平台</div>
          <h1>让每一笔采购<br />都<span>透明 · 协同 · 可追溯</span></h1>
          <p class="hero-desc">贯通供应商准入、寻源比价、订单协同、到货质检、合同结算与合规风控，构建端到端供应链协同闭环。</p>
        </div>

        <div class="hero-features">
          <div class="feature">
            <div class="feature-icon"><el-icon><Connection /></el-icon></div>
            <div><strong>全链路协同</strong><span>14 个业务域 · 185 项能力</span></div>
          </div>
          <div class="feature">
            <div class="feature-icon"><el-icon><CircleCheck /></el-icon></div>
            <div><strong>风险合规可控</strong><span>准入审核 · 绩效评估 · 预警留痕</span></div>
          </div>
          <div class="feature">
            <div class="feature-icon"><el-icon><DataAnalysis /></el-icon></div>
            <div><strong>数据驱动决策</strong><span>采购分析 · 价格趋势 · 降本洞察</span></div>
          </div>
        </div>

        <div class="hero-foot">© 2026 云链智采 · 供应商协同采购系统</div>
      </div>
    </section>

    <!-- 右侧登录表单区 -->
    <section class="login-panel">
      <div class="panel-card">
        <div class="panel-brand">
          <img src="/logo.svg" alt="云链智采" class="panel-logo" />
          <div>
            <div class="panel-title">云链智采</div>
            <div class="panel-sub">供应商协同采购系统</div>
          </div>
        </div>

        <div class="panel-welcome">
          <h2>欢迎登录</h2>
          <p>请使用您的账号进入工作台</p>
        </div>

        <el-alert
          v-if="notice"
          :title="notice"
          type="warning"
          :closable="false"
          show-icon
          class="login-notice"
        />

        <el-form class="login-form" @submit.prevent="doLogin">
          <el-form-item>
            <el-input
              v-model="form.username"
              size="large"
              placeholder="请输入用户名"
              clearable
              @input="errMsg = ''"
            >
              <template #prefix><el-icon><User /></el-icon></template>
            </el-input>
          </el-form-item>

          <el-form-item>
            <el-input
              v-model="form.password"
              type="password"
              size="large"
              placeholder="请输入密码"
              show-password
              @input="errMsg = ''"
            >
              <template #prefix><el-icon><Lock /></el-icon></template>
            </el-input>
          </el-form-item>

          <el-form-item>
            <div class="captcha-row">
              <el-input
                v-model="form.captchaAnswer"
                size="large"
                placeholder="请输入右侧算式结果"
                @keyup.enter="doLogin"
                @input="errMsg = ''"
              >
                <template #prefix><el-icon><Key /></el-icon></template>
              </el-input>
              <div class="captcha-box" title="点击刷新验证码" @click="loadCaptcha">
                <img v-if="captchaImage" :src="captchaImage" alt="验证码" class="captcha-img" />
                <span v-else class="captcha-loading">加载中</span>
              </div>
            </div>
          </el-form-item>

          <div class="form-extra">
            <el-checkbox v-model="rememberUser">记住账号</el-checkbox>
            <span class="captcha-tip">看不清？点击图片刷新</span>
          </div>

          <el-alert v-if="errMsg" :title="errMsg" type="error" :closable="false" show-icon class="err-alert" />

          <el-button
            type="primary"
            size="large"
            class="submit-btn"
            :loading="loading"
            native-type="submit"
          >
            <el-icon v-if="!loading"><ArrowRight /></el-icon>
            <span>登 录</span>
          </el-button>
        </el-form>

        <div class="demo-row">
          <span class="demo-line"></span>
          <span class="demo-text">快速体验</span>
          <span class="demo-line"></span>
        </div>
        <el-button class="demo-btn" size="large" :loading="demoLoading" @click="doDemoLogin">
          一键演示登录
        </el-button>

        <div class="panel-foot">
          默认账号 <code>admin</code> / <code>admin123</code> · 验证码为图中算式结果
        </div>
      </div>
      <div class="panel-copyright">云链智采 CloudChain SRM · 安全会话保护</div>
    </section>
  </div>
</template>

<script>
import request from '@/utils/request'
import { markSessionVerified } from '@/router'

export default {
  name: 'Login',
  data() {
    return {
      form: { username: 'admin', password: '', captchaId: '', captchaAnswer: '' },
      captchaImage: '',
      rememberUser: true,
      loading: false,
      demoLoading: false,
      errMsg: '',
      notice: ''
    }
  },
  created() {
    const saved = localStorage.getItem('cc_remember_user')
    if (saved) {
      this.form.username = saved
      this.rememberUser = true
    }
    if (this.$route.query.reason === 'expired') {
      this.notice = '登录状态已失效或已在其他设备登录，请重新登录'
    }
    this.loadCaptcha()
  },
  methods: {
    async loadCaptcha() {
      try {
        const res = await request.get('/auth/captcha', { silent: true })
        this.captchaImage = res.data.image
        this.form.captchaId = res.data.captchaId
        this.form.captchaAnswer = ''
      } catch (e) {
        this.errMsg = '验证码加载失败，请检查后端服务'
      }
    },
    saveSession(data) {
      localStorage.setItem('token', data.token)
      localStorage.setItem('username', data.username || 'admin')
      localStorage.setItem('perms', JSON.stringify(data.perms || []))
      if (this.rememberUser) {
        localStorage.setItem('cc_remember_user', this.form.username)
      } else {
        localStorage.removeItem('cc_remember_user')
      }
      markSessionVerified()
    },
    async doLogin() {
      this.errMsg = ''
      if (!this.form.username.trim() || !this.form.password) {
        this.errMsg = '请输入用户名和密码'
        return
      }
      if (!this.form.captchaAnswer.trim()) {
        this.errMsg = '请输入验证码计算结果'
        return
      }
      this.loading = true
      try {
        const res = await request.post('/auth/login', this.form, { silent: true })
        this.saveSession(res.data)
        if (res.data.kickedNotice) {
          this.$message.warning(res.data.kickedNotice)
        } else if (res.data.passwordExpireNotice) {
          this.$message.warning(res.data.passwordExpireNotice)
        } else {
          this.$message.success('欢迎回来，' + (res.data.username || 'admin'))
        }
        const redirect = this.$route.query.redirect
        this.$router.replace(redirect && redirect !== '/login' ? redirect : '/home')
      } catch (e) {
        this.errMsg = e.message || '登录失败，请重试'
        // 验证码一次性：失败（含密码错）后必须换新码，否则重放必错
        this.loadCaptcha()
      } finally {
        this.loading = false
      }
    },
    async doDemoLogin() {
      this.errMsg = ''
      this.demoLoading = true
      try {
        const res = await request.post('/auth/demo-login', {}, { silent: true })
        this.saveSession(res.data)
        this.$message.success('已进入演示工作台')
        this.$router.replace('/home')
      } catch (e) {
        this.errMsg = e.message || '演示登录失败，请检查后端服务'
      } finally {
        this.demoLoading = false
      }
    }
  }
}
</script>

<style scoped>
.login-shell { display: flex; min-height: 100vh; background: #fff; }

/* ---------- 左侧品牌视觉 ---------- */
.login-hero {
  position: relative; flex: 1 1 54%; min-width: 420px; overflow: hidden;
  background: linear-gradient(155deg, #082c54 0%, #0b467f 48%, #0f6ca4 100%);
  color: #fff; display: flex;
}
.hero-grid {
  position: absolute; inset: 0; opacity: .16;
  background-image: linear-gradient(rgba(255,255,255,.18) 1px, transparent 1px),
                    linear-gradient(90deg, rgba(255,255,255,.18) 1px, transparent 1px);
  background-size: 40px 40px;
  mask-image: linear-gradient(180deg, #000 20%, transparent 100%);
}
.hero-glow { position: absolute; border-radius: 50%; filter: blur(60px); pointer-events: none; }
.glow-a { width: 420px; height: 420px; right: -110px; top: -130px; background: rgba(15, 181, 164, .32); }
.glow-b { width: 360px; height: 360px; left: -120px; bottom: -150px; background: rgba(20, 146, 200, .35); }
.hero-inner {
  position: relative; z-index: 2; width: 100%; max-width: 620px; margin: 0 auto;
  padding: 52px 56px 34px; display: flex; flex-direction: column;
}
.hero-brand { display: flex; align-items: center; gap: 14px; }
.hero-logo { width: 48px; height: 48px; filter: drop-shadow(0 6px 16px rgba(0,0,0,.22)); }
.hero-name { font-size: 22px; font-weight: 700; letter-spacing: 2px; }
.hero-en { font-size: 11px; letter-spacing: 3px; color: #8ce5dc; margin-top: 2px; font-weight: 600; }
.hero-copy { margin-top: 84px; }
.hero-badge {
  display: inline-block; padding: 5px 13px; border-radius: 20px; font-size: 12px;
  background: rgba(255,255,255,.12); border: 1px solid rgba(255,255,255,.22);
  color: #d6f5f1; letter-spacing: 1px;
}
.hero-copy h1 { font-size: 38px; line-height: 1.42; margin: 22px 0 18px; font-weight: 650; letter-spacing: 1px; }
.hero-copy h1 span { color: #6df0de; }
.hero-desc { font-size: 14px; line-height: 1.9; color: rgba(232, 243, 255, .82); max-width: 470px; }
.hero-features { margin-top: 46px; display: flex; flex-direction: column; gap: 16px; }
.feature { display: flex; align-items: center; gap: 14px; }
.feature-icon {
  width: 38px; height: 38px; flex: 0 0 38px; border-radius: 10px;
  background: rgba(255,255,255,.12); border: 1px solid rgba(255,255,255,.16);
  display: flex; align-items: center; justify-content: center; font-size: 18px; color: #7ff0e0;
}
.feature strong { display: block; font-size: 14px; font-weight: 600; }
.feature span { display: block; font-size: 12px; color: rgba(224, 240, 255, .7); margin-top: 2px; }
.hero-foot { margin-top: auto; padding-top: 30px; font-size: 11px; color: rgba(224, 240, 255, .52); letter-spacing: .4px; }

/* ---------- 右侧表单 ---------- */
.login-panel {
  flex: 0 0 46%; min-width: 420px; display: flex; flex-direction: column;
  align-items: center; justify-content: center; padding: 32px 40px;
  background: linear-gradient(180deg, #f7fbff 0%, #fff 100%);
}
.panel-card { width: 100%; max-width: 392px; }
.panel-brand { display: flex; align-items: center; gap: 11px; }
.panel-logo { width: 42px; height: 42px; }
.panel-title { font-size: 19px; font-weight: 700; color: #12345a; letter-spacing: 1px; }
.panel-sub { font-size: 12px; color: #7288a3; margin-top: 2px; }
.panel-welcome { margin: 30px 0 22px; }
.panel-welcome h2 { font-size: 25px; margin: 0 0 6px; color: #17324f; font-weight: 650; }
.panel-welcome p { margin: 0; font-size: 13px; color: #8595ab; }
.login-notice, .err-alert { margin-bottom: 14px; }
.login-form :deep(.el-input__wrapper) { padding: 2px 13px; background: #fbfdff; }
.login-form :deep(.el-input__prefix) { color: #7d98b6; margin-right: 7px; }
.login-form :deep(.el-form-item) { margin-bottom: 16px; }
.captcha-row { display: flex; gap: 10px; width: 100%; align-items: stretch; }
.captcha-row .el-input { flex: 1; }
.captcha-box {
  width: 122px; height: 40px; flex: 0 0 122px; border-radius: 7px; overflow: hidden;
  border: 1px solid #d5e2f0; background: #f0f5fa; cursor: pointer;
  display: flex; align-items: center; justify-content: center; transition: border-color .15s;
}
.captcha-box:hover { border-color: var(--cc-primary); }
.captcha-img { width: 100%; height: 100%; object-fit: cover; display: block; }
.captcha-loading { font-size: 12px; color: #8ea1b8; }
.form-extra { display: flex; align-items: center; justify-content: space-between; margin: -2px 0 16px; font-size: 12px; }
.form-extra :deep(.el-checkbox__label) { color: #5f728c; font-size: 12px; }
.captcha-tip { color: #97a7bb; }
.submit-btn { width: 100%; height: 44px; font-size: 15px; letter-spacing: 4px; font-weight: 600; }
.demo-row { display: flex; align-items: center; gap: 12px; margin: 22px 0 14px; }
.demo-line { flex: 1; height: 1px; background: #e5edf5; }
.demo-text { font-size: 12px; color: #9aa9bc; }
.demo-btn {
  width: 100%; height: 40px; background: #eef6fd; border-color: #cce0f3; color: #0f5ba8; font-weight: 500;
}
.demo-btn:hover { background: #e2f0fc; border-color: #9cc5e8; }
.panel-foot { margin-top: 20px; font-size: 12px; color: #93a3b7; text-align: center; }
.panel-foot code {
  background: #eef4fa; color: #0f5ba8; padding: 1px 6px; border-radius: 4px; font-size: 11.5px;
}
.panel-copyright { margin-top: 26px; font-size: 11px; color: #a8b6c8; }

@media (max-width: 980px) {
  .login-hero { display: none; }
  .login-panel { flex: 1; min-width: 0; }
}
</style>

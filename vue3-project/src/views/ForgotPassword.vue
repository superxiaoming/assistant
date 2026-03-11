<template>
  <div class="forgot-container">
    <div class="forgot-box">
      <h2 class="title">找回密码</h2>
      <el-form
        ref="forgotFormRef"
        :model="forgotForm"
        :rules="rules"
        class="forgot-form"
        label-width="0">
        <el-form-item prop="code">
          <div class="code-input">
            <el-input
              v-model="forgotForm.code"
              placeholder="请输入验证码"
              prefix-icon="Key"
              size="large" />
            <el-button size="large" :disabled="countdown > 0" @click="sendCode">
              {{ countdown > 0 ? `${countdown}s` : '获取验证码' }}
            </el-button>
          </div>
        </el-form-item>
        <el-form-item prop="newPassword">
          <el-input
            v-model="forgotForm.newPassword"
            type="password"
            placeholder="请输入新密码"
            prefix-icon="Lock"
            size="large"
            show-password />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            size="large"
            class="submit-btn"
            :loading="loading"
            @click="handleSubmit">
            重置密码
          </el-button>
        </el-form-item>
        <el-form-item>
          <div class="login-link">
            想起密码了？
            <el-link type="primary" @click="goToLogin">立即登录</el-link>
          </div>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const router = useRouter()
const forgotFormRef = ref(null)
const loading = ref(false)
const countdown = ref(0)

const forgotForm = reactive({
  code: '',
  newPassword: '',
})

const rules = {
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { len: 6, message: '验证码为6位数字', trigger: 'blur' },
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' },
  ],
}

const sendCode = () => {
  countdown.value = 60
  const timer = setInterval(() => {
    countdown.value--
    if (countdown.value <= 0) {
      clearInterval(timer)
    }
  }, 1000)

  ElMessage.success('验证码已发送')
}

const handleSubmit = async () => {
  if (!forgotFormRef.value) return

  await forgotFormRef.value.validate((valid) => {
    if (valid) {
      loading.value = true
      setTimeout(() => {
        ElMessage.success('密码重置成功')
        loading.value = false
        router.push('/login')
      }, 1000)
    }
  })
}

const goToLogin = () => {
  router.push('/login')
}
</script>

<style lang="less" scoped>
.forgot-container {
  width: 100%;
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #1890ff 0%, #096dd9 100%);
}

.forgot-box {
  width: 420px;
  padding: 40px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
}

.title {
  text-align: center;
  margin-bottom: 32px;
  color: #303133;
  font-size: 24px;
  font-weight: 600;
}

.forgot-form {
  :deep(.el-input__wrapper) {
    padding: 4px 12px;
  }
}

.code-input {
  display: flex;
  gap: 12px;

  :deep(.el-input) {
    flex: 1;
  }
}

.submit-btn {
  width: 100%;
  background: #1890ff;
  border-color: #1890ff;

  &:hover {
    background: #40a9ff;
    border-color: #40a9ff;
  }
}

.login-link {
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  color: #606266;
}
</style>

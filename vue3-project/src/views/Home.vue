<template>
  <div class="home-container">
    <div class="header">
      <div class="header-left">
        <div class="logo">
          <el-icon :size="28" color="#409EFF"><Reading /></el-icon>
          <span class="logo-text">智能助手</span>
        </div>
        <el-menu
          mode="horizontal"
          :default-active="activeMenu"
          class="header-menu"
          :ellipsis="false"
          @select="handleMenuSelect">
          <el-menu-item index="home">首页</el-menu-item>
          <el-menu-item index="ai">智能助手</el-menu-item>
          <el-menu-item index="knowledge" v-if="user?.roleId === 'admin'"
            >知识管理</el-menu-item
          >
          <el-menu-item index="system" v-if="user?.roleId === 'admin'"
            >系统管理</el-menu-item
          >
        </el-menu>
      </div>
      <div class="header-right">
        <span class="username">欢迎，{{ user?.username || '用户' }}</span>
        <el-button type="danger" size="small" @click="handleLogout">
          退出登录
        </el-button>
      </div>
    </div>
    <div class="main-content">
      <component :is="currentComponent" />
    </div>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'
import { Reading } from '@element-plus/icons-vue'
import HomePage from '../components/HomePage.vue'
import AiAssistant from '../components/AiAssistant.vue'
import KnowledgeManagement from '../components/KnowledgeManagement.vue'
import SystemManagement from '../components/SystemManagement.vue'

const router = useRouter()
const store = useStore()

const user = computed(() => store.getters.user)
const activeMenu = ref('home')

const componentMap = {
  home: HomePage,
  ai: AiAssistant,
  knowledge: KnowledgeManagement,
  system: SystemManagement,
}

const currentComponent = computed(() => componentMap[activeMenu.value])

const handleMenuSelect = (key) => {
  activeMenu.value = key
}

const handleLogout = () => {
  store.dispatch('logout')
  ElMessage.success('已退出登录')
  router.push('/login')
}
</script>

<style lang="less" scoped>
.home-container {
  width: 100%;
  min-height: 100vh;
  background: #f0f2f5;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 24px;
  height: 64px;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.header-left {
  display: flex;
  align-items: center;
  gap: 24px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 8px;

  .logo-text {
    font-size: 20px;
    font-weight: 600;
    color: #303133;
  }
}

.header-menu {
  border-bottom: none;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;

  .username {
    color: #606266;
  }
}

.main-content {
  min-height: calc(100vh - 64px);
}
</style>

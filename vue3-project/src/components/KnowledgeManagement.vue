<template>
  <div class="knowledge-management">
    <el-card class="knowledge-card">
      <div class="knowledge-content">
        <aside class="left-menu">
          <el-menu :default-active="activeMenu" @select="handleMenuSelect">
            <el-menu-item index="model">
              <el-icon><Monitor /></el-icon>
              <span>模型管理</span>
            </el-menu-item>
          </el-menu>
        </aside>
        <main class="right-content">
          <ModelManagement v-if="activeMenu === 'model'" />
        </main>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Monitor } from '@element-plus/icons-vue'
import ModelManagement from './ModelManagement.vue'

const activeMenu = ref('model')

const handleMenuSelect = (key) => {
  activeMenu.value = key
}
</script>

<style lang="less" scoped>
.knowledge-management {
  padding: 24px;

  .knowledge-card {
    min-height: calc(100vh - 112px);
  }

  .knowledge-content {
    display: flex;
    min-height: 500px;
  }

  .left-menu {
    width: 200px;
    border-right: 1px solid #e4e7ed;

    :deep(.el-menu) {
      border-right: none;
    }
  }

  .right-content {
    flex: 1;
    padding: 20px;
  }
}
</style>

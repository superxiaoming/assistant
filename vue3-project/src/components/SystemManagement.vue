<template>
  <div class="system-management">
    <el-card class="system-card">
      <div class="system-content">
        <aside class="left-menu">
          <el-menu :default-active="activeMenu" @select="handleMenuSelect">
            <el-menu-item index="user">
              <el-icon><User /></el-icon>
              <span>用户管理</span>
            </el-menu-item>
            <el-menu-item index="role">
              <el-icon><UserFilled /></el-icon>
              <span>角色管理</span>
            </el-menu-item>
          </el-menu>
        </aside>
        <main class="right-content">
          <UserManagement v-if="activeMenu === 'user'" />
          <RoleManagement v-if="activeMenu === 'role'" />
        </main>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { User, UserFilled } from '@element-plus/icons-vue'
import UserManagement from './UserManagement.vue'
import RoleManagement from './RoleManagement.vue'

const activeMenu = ref('user')

const handleMenuSelect = (key) => {
  activeMenu.value = key
}
</script>

<style lang="less" scoped>
.system-management {
  padding: 24px;

  .system-card {
    min-height: calc(100vh - 112px);
  }

  .system-content {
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

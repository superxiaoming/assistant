<template>
  <div class="home-page">
    <el-card class="welcome-card">
      <template #header>
        <div class="card-header">
          <span>欢迎回来</span>
        </div>
      </template>
      <div class="welcome-content">
        <el-icon :size="48" color="#409EFF"><House /></el-icon>
        <p>恭喜您已成功登录系统！</p>
        <p class="sub-text">这是您的首页内容</p>
      </div>
    </el-card>

    <el-row :gutter="20" class="info-row">
      <el-col :span="8">
        <el-card shadow="hover">
          <div class="info-card">
            <el-icon :size="32" color="#67C23A"><Document /></el-icon>
            <div class="info-text">
              <div class="info-num">128</div>
              <div class="info-label">文档数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover">
          <div class="info-card">
            <el-icon :size="32" color="#E6A23C"><User /></el-icon>
            <div class="info-text">
              <div class="info-num">56</div>
              <div class="info-label">在线用户</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover">
          <div class="info-card">
            <el-icon :size="32" color="#F56C6C"><Clock /></el-icon>
            <div class="info-text">
              <div class="info-num">24</div>
              <div class="info-label">待办事项</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { House, Document, User, Clock } from '@element-plus/icons-vue'
</script>

<style lang="less" scoped>
.home-page {
  padding: 24px;
}

.welcome-card {
  margin-bottom: 24px;

  .card-header {
    font-size: 18px;
    font-weight: 600;
  }
}

.welcome-content {
  text-align: center;
  padding: 40px 0;

  p {
    margin-top: 16px;
    font-size: 18px;
    color: #303133;
  }

  .sub-text {
    font-size: 14px;
    color: #909399;
  }
}

.info-row {
  .el-col {
    margin-bottom: 20px;
  }
}

.info-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
}

.info-text {
  .info-num {
    font-size: 28px;
    font-weight: 600;
    color: #303133;
  }

  .info-label {
    font-size: 14px;
    color: #909399;
    margin-top: 4px;
  }
}
</style>

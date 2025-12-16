<template>
  <div>
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>患者总数</span>
            </div>
          </template>
          <div class="card-content">
            <h2>{{ statistics.patientCount }}</h2>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>今日新增</span>
            </div>
          </template>
          <div class="card-content">
            <h2>{{ statistics.todayNew }}</h2>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>待处理事项</span>
            </div>
          </template>
          <div class="card-content">
            <h2>{{ statistics.pendingCount }}</h2>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>知识库文章</span>
            </div>
          </template>
          <div class="card-content">
            <h2>{{ statistics.articleCount }}</h2>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>快捷入口</span>
            </div>
          </template>
          <div class="quick-links">
            <el-button type="primary" @click="$router.push('/doctor/patients')">患者管理</el-button>
            <el-button type="success" @click="$router.push('/doctor/health')">健康数据</el-button>
            <el-button type="warning" @click="$router.push('/doctor/knowledge')">知识库</el-button>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>系统公告</span>
            </div>
          </template>
          <div class="notice-list">
            <div v-for="notice in notices" :key="notice.id" class="notice-item">
              <span class="notice-title">{{ notice.title }}</span>
              <span class="notice-time">{{ notice.time }}</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/api/request'

const statistics = ref({
  patientCount: 0,
  todayNew: 0,
  pendingCount: 0,
  articleCount: 0
})

const notices = ref([])

onMounted(() => {
  // 获取统计数据
  request.get('/statistics/doctor').then(res => {
    if (res.data.code === 0) {
      statistics.value = res.data.data
    }
  })

  // 获取系统公告
  request.get('/notice/list').then(res => {
    if (res.data.code === 0) {
      notices.value = res.data.data
    }
  })
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.card-content {
  text-align: center;
  padding: 20px 0;
}
.quick-links {
  display: flex;
  gap: 10px;
  justify-content: center;
  padding: 20px 0;
}
.notice-list {
  padding: 10px 0;
}
.notice-item {
  display: flex;
  justify-content: space-between;
  padding: 10px 0;
  border-bottom: 1px solid #eee;
}
.notice-item:last-child {
  border-bottom: none;
}
.notice-time {
  color: #999;
  font-size: 14px;
}
</style> 
<template>
  <el-card>
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center;">
        <span style="font-size: 18px; font-weight: bold;">健康知识</span>
      </div>
    </template>
    
    <div class="article-list">
      <el-card v-for="article in articles" :key="article.id" class="article-item" shadow="hover">
        <template #header>
          <div class="article-header">
            <h3 class="article-title">{{ article.title }}</h3>
            <span class="article-time">{{ formatDate(article.createTime) }}</span>
          </div>
        </template>
        <div class="article-content">
          <div class="article-body" v-html="article.content"></div>
        </div>
      </el-card>
    </div>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/api/request'

const articles = ref([])

function loadArticles() {
  request.get('/knowledge/all').then(res => {
    articles.value = res.data
  })
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

onMounted(() => {
  loadArticles()
})
</script>

<style scoped>
.article-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.article-item {
  margin-bottom: 0;
}

.article-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.article-title {
  margin: 0;
  font-size: 18px;
  color: #303133;
}

.article-time {
  color: #909399;
  font-size: 14px;
}

.article-content {
  color: #606266;
}

.article-body {
  line-height: 1.8;
  color: #303133;
  white-space: pre-wrap;
}
</style> 
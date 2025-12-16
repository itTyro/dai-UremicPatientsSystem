<template>
  <el-card>
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center;">
        <span style="font-size: 18px; font-weight: bold;">健康知识</span>
        <el-input
          v-model="searchKeyword"
          placeholder="搜索文章"
          style="width: 200px"
          clearable
          @clear="loadArticles"
        >
          <template #append>
            <el-button @click="loadArticles">
              <el-icon><Search /></el-icon>
            </el-button>
          </template>
        </el-input>
      </div>
    </template>
    
    <div class="article-list">
      <el-card v-for="article in articles" :key="article.id" class="article-item" shadow="hover">
        <template #header>
          <div class="article-header">
            <h3 class="article-title">{{ article.title }}</h3>
            <span class="article-time">{{ article.createTime }}</span>
          </div>
        </template>
        <div class="article-content">
          <p class="article-summary">{{ article.summary }}</p>
          <div class="article-footer">
            <el-button type="primary" link @click="showArticle(article)">阅读全文</el-button>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 文章详情对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="currentArticle.title"
      width="60%"
    >
      <div class="article-detail">
        <div class="article-meta">
          <span>发布时间：{{ currentArticle.createTime }}</span>
        </div>
        <div class="article-body" v-html="currentArticle.content"></div>
      </div>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import request from '@/api/request'

const articles = ref([])
const searchKeyword = ref('')
const dialogVisible = ref(false)
const currentArticle = ref({})

function loadArticles() {
  request.get('/article/list', {
    params: {
      keyword: searchKeyword.value
    }
  }).then(res => {
    articles.value = res.data
  })
}

function showArticle(article) {
  currentArticle.value = article
  dialogVisible.value = true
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

.article-summary {
  margin: 10px 0;
  line-height: 1.6;
}

.article-footer {
  margin-top: 10px;
  text-align: right;
}

.article-detail {
  padding: 20px;
}

.article-meta {
  color: #909399;
  margin-bottom: 20px;
}

.article-body {
  line-height: 1.8;
  color: #303133;
}
</style>
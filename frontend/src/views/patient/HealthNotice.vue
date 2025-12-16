<template>
  <el-card>
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center;">
        <span style="font-size: 18px; font-weight: bold;">健康通知</span>
        <el-button type="primary" @click="markAllRead" :disabled="!hasUnread">全部标为已读</el-button>
      </div>
    </template>
    
    <el-table :data="warningMessages" border stripe>
      <el-table-column prop="content" label="预警内容" min-width="300"/>
      <el-table-column prop="createTime" label="发送时间" width="180"/>
      <el-table-column label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.readFlag === 0 ? 'danger' : 'success'">
            {{ scope.row.readFlag === 0 ? '未读' : '已读' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="scope">
          <el-button 
            v-if="scope.row.readFlag === 0"
            type="primary" 
            link
            @click="markRead(scope.row.id)"
          >
            标为已读
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'

const warningMessages = ref([])

const hasUnread = computed(() => {
  return warningMessages.value.some(msg => msg.readFlag === 0)
})

function loadMessages() {
  const userId = localStorage.getItem('userId')
  request.get(`/message/user/${userId}`).then(res => {
    warningMessages.value = res.data.filter(msg => msg.type === 1)
  })
}

function markRead(id) {
  request.put(`/message/read/${id}`).then(res => {
    if (res.data) {
      ElMessage.success('标记成功')
      loadMessages()
    }
  })
}

function markAllRead() {
  const unreadMessages = warningMessages.value.filter(msg => msg.readFlag === 0)
  
  Promise.all(unreadMessages.map(msg => 
    request.put(`/message/read/${msg.id}`)
  )).then(() => {
    ElMessage.success('全部标记成功')
    loadMessages()
  })
}

onMounted(() => {
  loadMessages()
})
</script>
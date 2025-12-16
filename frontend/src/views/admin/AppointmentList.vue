<template>
  <el-card>
    <template #header>
      <span style="font-size:18px;font-weight:bold;">预约管理</span>
    </template>
    <el-table :data="pagedAppointments" border stripe style="width:100%">
      <el-table-column label="序号" width="60">
        <template #default="{ $index }">
          {{ (page.current - 1) * page.size + $index + 1 }}
        </template>
      </el-table-column>
      <el-table-column prop="userName" label="患者姓名"/>
      <el-table-column prop="date" label="预约时间">
        <template #default="scope">
          {{ formatDate(scope.row.date) }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">
            {{ getStatusText(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间">
        <template #default="scope">
          {{ formatDate(scope.row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{row}">
          <el-select v-model="row.status" placeholder="修改状态" @change="updateStatus(row)">
            <el-option :value="0" label="待处理" />
            <el-option :value="1" label="已完成" />
            <el-option :value="2" label="已取消" />
          </el-select>
          <el-popconfirm title="确定删除该预约吗？" @confirm="remove(row.id)">
            <template #reference>
              <el-button size="small" type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination
      v-model="page.current"
      :page-size="page.size"
      :total="page.total"
      layout="total, prev, pager, next, jumper"
      class="mt-2"
      @current-change="load"
      @size-change="load"
    />
  </el-card>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'

const appointments = ref([])
const page = ref({ current: 1, size: 10, total: 0 })
const currentUser = ref(JSON.parse(localStorage.getItem('user') || '{}'))

const pagedAppointments = computed(() => {
  page.value.total = appointments.value.length
  const start = (page.value.current - 1) * page.value.size
  return appointments.value.slice(start, start + page.value.size)
})

function load() {
  request.get('/appointment/all').then(res => {
    if (res.data.code === 0) {
      // 只显示当前医生的预约
      appointments.value = res.data.data.filter(apt => apt.doctorId === currentUser.value.id)
    }
  })
}

function updateStatus(row) {
  request.put('/appointment', row).then(res => {
    if (res.data) {
      ElMessage.success('状态已更新')
      load()
    }
  })
}

function remove(id) {
  request.delete(`/appointment/${id}`).then(res => {
    if (res.data) {
      ElMessage.success('删除成功')
      load()
    }
  })
}

function getStatusType(status) {
  const types = {
    0: 'warning',  // 待处理
    1: 'success',  // 已完成
    2: 'info'      // 已取消
  }
  return types[status] || 'info'
}

function getStatusText(status) {
  const texts = {
    0: '待处理',
    1: '已完成',
    2: '已取消'
  }
  return texts[status] || '未知'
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
  if (currentUser.value.role !== 2) {
    ElMessage.error('无权访问')
    return
  }
  load()
})
</script>

<style scoped>
.mt-2 {
  margin-top: 20px;
}
</style> 
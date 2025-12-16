<template>
  <el-card>
    <template #header>
      <span style="font-size:18px;font-weight:bold;">健康档案管理</span>
    </template>
    <el-form :inline="true" :model="search" class="mb-2">
      <el-form-item label="姓名">
        <el-input v-model="search.name" placeholder="输入姓名" clearable />
      </el-form-item>
      <el-form-item label="用户名">
        <el-input v-model="search.username" placeholder="输入用户名" clearable />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="load">搜索</el-button>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
    </el-form>
    <el-table :data="pagedUsers" border stripe style="width:100%">
      <el-table-column label="序号" width="60">
        <template #default="{ $index }">
          {{ (page.current - 1) * page.size + $index + 1 }}
        </template>
      </el-table-column>
      <el-table-column prop="username" label="用户名"/>
      <el-table-column prop="name" label="姓名"/>
      <el-table-column prop="age" label="年龄"/>
      <el-table-column prop="gender" label="性别" :formatter="row=>row.gender===1?'男':'女'"/>
      <el-table-column prop="phone" label="电话"/>
      <el-table-column label="操作" width="120">
        <template #default="{row}">
          <el-button size="small" @click="showHealth(row)">健康信息</el-button>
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
    <!-- 健康信息弹窗 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="800px">
      <el-table :data="healthRecords" border stripe>
        <el-table-column prop="recordTime" label="时间" width="170"/>
        <el-table-column prop="weight" label="体重" />
        <el-table-column prop="bmi" label="BMI" />
        <el-table-column prop="bloodPressureHigh" label="收缩压" />
        <el-table-column prop="bloodPressureLow" label="舒张压" />
        <el-table-column prop="bloodSugar" label="血糖" />
        <el-table-column prop="potassium" label="血钾" />
        <el-table-column prop="cholesterol" label="胆固醇" />
        <el-table-column prop="creatinine" label="肌酐" />
      </el-table>
    </el-dialog>
  </el-card>
</template>
<script setup>
import { ref, reactive, computed } from 'vue'
import request from '@/api/request'
const users = ref([])
const search = reactive({ name: '', username: '' })
const page = reactive({ current: 1, size: 10, total: 0 })
const dialogVisible = ref(false)
const healthRecords = ref([])
const dialogTitle = ref('健康信息')
const pagedUsers = computed(() => {
  let filtered = users.value.filter(u => {
    return (!search.username || u.username.includes(search.username)) &&
           (!search.name || u.name.includes(search.name))
  })
  page.total = filtered.length
  const start = (page.current - 1) * page.size
  return filtered.slice(start, start + page.size)
})
function load() {
  request.get('/user/all').then(res => {
    users.value = res.data
  })
}
function reset() {
  search.name = ''
  search.username = ''
  load()
}
function showHealth(row) {
  request.get(`/healthRecord/user/${row.id}`).then(res => {
    healthRecords.value = res.data
    dialogTitle.value = `${row.name}（${row.username}）的健康信息`
    dialogVisible.value = true
  })
}
load()
</script> 
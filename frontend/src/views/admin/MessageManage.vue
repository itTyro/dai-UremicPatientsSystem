<template>
  <el-card>
    <template #header>
      <div style="display:flex;align-items:center;justify-content:space-between;">
        <span style="font-size:18px;font-weight:bold;">健康建议管理</span>
        <el-button type="primary" @click="openDialog()">发布建议</el-button>
      </div>
    </template>
    <el-table :data="pagedList" border stripe style="width:100%">
      <el-table-column label="序号" width="60">
        <template #default="{ $index }">
          {{ (page.current - 1) * page.size + $index + 1 }}
        </template>
      </el-table-column>
      <el-table-column prop="userName" label="接收人"/>
      <el-table-column prop="content" label="内容"/>
      <el-table-column prop="createTime" label="发布时间"/>
      <el-table-column label="操作" width="120">
        <template #default="{row}">
          <el-popconfirm title="确定删除该建议吗？" @confirm="remove(row.id)">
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
    <!-- 发布建议弹窗 -->
    <el-dialog v-model="dialogVisible" title="发布健康建议" width="500px">
      <el-form :model="editRow" label-width="80px" :rules="rules" ref="formRef">
        <el-form-item label="接收人" prop="userId">
          <el-select v-model="editRow.userId" placeholder="请选择接收人" style="width: 100%">
            <el-option label="全部患者" :value="null" />
            <el-option
              v-for="user in userList"
              :key="user.id"
              :label="user.name"
              :value="user.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input v-model="editRow.content" type="textarea" :rows="6" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="save">发布</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>
<script setup>
import { ref, computed } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'
const list = ref([])
const userList = ref([])
const dialogVisible = ref(false)
const editRow = ref({})
const formRef = ref()
const page = ref({ current: 1, size: 10, total: 0 })
const rules = {
  content: [{ required: true, message: '请输入建议内容', trigger: 'blur' }]
}
const pagedList = computed(() => {
  page.value.total = list.value.length
  const start = (page.value.current - 1) * page.value.size
  return list.value.slice(start, start + page.value.size)
})
function load() {
  request.get('/message/all').then(res => {
    list.value = res.data.filter(i => i.type === 0)
  })
}
function loadUsers() {
  request.get('/user/all').then(res => {
    userList.value = res.data.filter(u => u.role === 0)
  })
}
function openDialog() {
  editRow.value = { type: 0 }
  dialogVisible.value = true
  loadUsers()
}
function save() {
  formRef.value.validate(valid => {
    if (!valid) return
    // 如果userId为空，批量发给所有患者
    if (!editRow.value.userId) {
      request.get('/user/all').then(res => {
        const users = res.data.filter(u => u.role === 0)
        Promise.all(users.map(u => request.post('/message', { ...editRow.value, userId: u.id }))).then(() => {
          ElMessage.success('已发布给全部患者')
          dialogVisible.value = false
          load()
        })
      })
    } else {
      request.post('/message', editRow.value).then(() => {
        ElMessage.success('发布成功')
        dialogVisible.value = false
        load()
      })
    }
  })
}
function remove(id) {
  request.delete(`/message/${id}`).then(() => {
    ElMessage.success('删除成功')
    load()
  })
}
load()
</script> 
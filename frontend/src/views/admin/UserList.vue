<template>
  <el-card>
    <template #header>
      <div style="display:flex;align-items:center;justify-content:space-between;">
        <span style="font-size:18px;font-weight:bold;">用户管理</span>
        <el-button type="primary" @click="openDialog()">新增用户</el-button>
      </div>
    </template>
    <el-form :inline="true" :model="search" class="mb-2">
      <el-form-item label="用户名">
        <el-input v-model="search.username" placeholder="输入用户名" clearable />
      </el-form-item>
      <el-form-item label="姓名">
        <el-input v-model="search.name" placeholder="输入姓名" clearable />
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
      <el-table-column prop="role" label="角色" :formatter="row=>row.role===1?'管理员':'患者'"/>
      <el-table-column label="操作" width="180">
        <template #default="{row}">
          <el-button size="small" @click="editUser(row)">编辑</el-button>
          <el-popconfirm title="确定删除该用户吗？" @confirm="remove(row.id)">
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
    <!-- 编辑/新增弹窗 -->
    <el-dialog v-model="dialogVisible" :title="editRow.id?'编辑用户':'新增用户'" width="400px">
      <el-form :model="editRow" label-width="80px" :rules="rules" ref="formRef">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="editRow.username" :disabled="!!editRow.id" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="editRow.password" type="password" show-password />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="editRow.name" />
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input v-model="editRow.age" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="editRow.gender">
            <el-radio :label="1">男</el-radio>
            <el-radio :label="0">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="editRow.phone" />
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-radio-group v-model="editRow.role">
            <el-radio :label="0">患者</el-radio>
            <el-radio :label="1">管理员</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>
<script setup>
import { ref, reactive, computed } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'
const users = ref([])
const search = reactive({ username: '', name: '' })
const page = reactive({ current: 1, size: 10, total: 0 })
const dialogVisible = ref(false)
const editRow = ref({})
const formRef = ref()
const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  age: [{ required: true, message: '请输入年龄', trigger: 'blur' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  phone: [{ required: true, message: '请输入电话', trigger: 'blur' }],
  role: [{ required: true, message: '请选择角色', trigger: 'change' }]
}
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
  search.username = ''
  search.name = ''
  load()
}
function openDialog(row) {
  editRow.value = row ? { ...row, password: '' } : {}
  dialogVisible.value = true
}
function editUser(row) {
  openDialog(row)
}
function save() {
  formRef.value.validate(valid => {
    if (!valid) return
    const api = editRow.value.id ? request.put : request.post
    api('/user', editRow.value).then(() => {
      ElMessage.success('保存成功')
      dialogVisible.value = false
      load()
    })
  })
}
function remove(id) {
  request.delete(`/user/${id}`).then(() => {
    ElMessage.success('删除成功')
    load()
  })
}
load()
</script> 
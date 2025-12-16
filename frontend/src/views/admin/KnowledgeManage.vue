<template>
  <el-card>
    <template #header>
      <div style="display:flex;align-items:center;justify-content:space-between;">
        <span style="font-size:18px;font-weight:bold;">健康知识管理</span>
        <el-button type="primary" @click="openDialog()">新增知识</el-button>
      </div>
    </template>
    <el-table :data="pagedList" border stripe style="width:100%">
      <el-table-column label="序号" width="60">
        <template #default="{ $index }">
          {{ (page.current - 1) * page.size + $index + 1 }}
        </template>
      </el-table-column>
      <el-table-column prop="title" label="标题"/>
      <el-table-column prop="createTime" label="创建时间"/>
      <el-table-column label="操作" width="160">
        <template #default="{row}">
          <el-button size="small" @click="openDialog(row)">编辑</el-button>
          <el-popconfirm title="确定删除该知识吗？" @confirm="remove(row.id)">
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
    <el-dialog v-model="dialogVisible" :title="editRow.id?'编辑知识':'新增知识'" width="500px">
      <el-form :model="editRow" label-width="80px" :rules="rules" ref="formRef">
        <el-form-item label="标题" prop="title">
          <el-input v-model="editRow.title" />
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input v-model="editRow.content" type="textarea" :rows="6" />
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
import { ref, computed } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'
const list = ref([])
const dialogVisible = ref(false)
const editRow = ref({})
const formRef = ref()
const page = ref({ current: 1, size: 10, total: 0 })
const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}
const pagedList = computed(() => {
  page.value.total = list.value.length
  const start = (page.value.current - 1) * page.value.size
  return list.value.slice(start, start + page.value.size)
})
function load() {
  request.get('/knowledge/all').then(res => {
    list.value = res.data
  })
}
function openDialog(row) {
  editRow.value = row ? { ...row } : {}
  dialogVisible.value = true
}
function save() {
  formRef.value.validate(valid => {
    if (!valid) return
    const api = editRow.value.id ? request.put : request.post
    api('/knowledge', editRow.value).then(() => {
      ElMessage.success('保存成功')
      dialogVisible.value = false
      load()
    })
  })
}
function remove(id) {
  request.delete(`/knowledge/${id}`).then(() => {
    ElMessage.success('删除成功')
    load()
  })
}
load()
</script>

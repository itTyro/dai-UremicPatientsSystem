<template>
  <el-container style="height: 100vh;">
    <el-aside width="200px" style="background-color: #304156;">
      <div class="logo">
        <h2 style="color: white; text-align: center; margin: 20px 0;">医生工作台</h2>
      </div>
      <el-menu
        :default-active="activeMenu"
        class="el-menu-vertical"
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409EFF"
        router
      >
        <el-menu-item index="/doctor">
          <el-icon><HomeFilled /></el-icon>
          <span>数据分析</span>
        </el-menu-item>
        <el-menu-item index="/doctor/records">
          <el-icon><User /></el-icon>
          <span>健康档案</span>
        </el-menu-item>
            <!-- <el-menu-item index="/doctor/health">
            <el-icon><DataLine /></el-icon>
            <span>健康档案</span>
            </el-menu-item> -->
        <el-menu-item index="/doctor/knowledge">
          <el-icon><DataLine /></el-icon>
          <span>健康知识    </span>
        </el-menu-item>
        <el-menu-item index="/doctor/message">
          <el-icon><DataLine /></el-icon>
          <span>健康建议</span>
        </el-menu-item>
        <el-menu-item index="/doctor/warning">
          <el-icon><DataLine /></el-icon>
          <span>数据预警</span>
        </el-menu-item>
        <el-menu-item index="/doctor/appointments">
          <el-icon><Reading /></el-icon>
          <span>预约处理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    
    <el-container>
      <el-header style="background-color: white; border-bottom: 1px solid #dcdfe6;">
        <div style="display: flex; justify-content: space-between; align-items: center; height: 100%;">
          <h2>尿毒症患者健康管理系统</h2>
          <el-dropdown @command="handleCommand">
            <span class="el-dropdown-link">
              {{ user.name }}<el-icon class="el-icon--right"><arrow-down /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      
      <el-main>
        <router-view></router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { HomeFilled, User, DataLine, Reading, ArrowDown } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const activeMenu = ref(route.path)
const user = ref(JSON.parse(localStorage.getItem('user') || '{}'))

onMounted(() => {
  if (!user.value.id || user.value.role !== 2) {
    ElMessage.error('请先登录')
    router.push('/login')
  }
})

function handleCommand(command) {
  if (command === 'logout') {
    localStorage.removeItem('user')
    router.push('/login')
  }
}
</script>

<style scoped>
.el-menu-vertical {
  border-right: none;
}
.el-dropdown-link {
  cursor: pointer;
  display: flex;
  align-items: center;
}
.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
}
</style> 
<template>
  <el-container style="height: 100vh;">
    <!-- 侧边栏 -->
    <el-aside :width="collapsed ? '64px' : '200px'" class="sidebar">
      <div class="logo" v-if="!collapsed">
        <el-icon><UserFilled /></el-icon>
        <span>健康管理</span>
      </div>
      <el-menu
        :default-active="activeMenu"
        class="el-menu-vertical-demo"
        :collapse="collapsed"
        router
        background-color="#001529"
        text-color="#fff"
        active-text-color="#ffd04b"
      >
        <slot name="menu"></slot>
      </el-menu>
    </el-aside>
    <!-- 主体 -->
    <el-container>
      <!-- 顶部栏 -->
      <el-header class="header-bar">
        <el-button link @click="collapsed = !collapsed" style="margin-right: 10px;">
          <el-icon><Menu /></el-icon>
        </el-button>
        <div class="header-title">
          <slot name="header"></slot>
        </div>
        <div class="header-user">
          <el-dropdown>
            <span class="el-dropdown-link">
              <!-- <el-avatar :size="32" icon="UserFilled" /> -->
              <span style="margin-left:8px;">{{ user?.name || '未登录' }}</span>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <!-- 内容区 -->
      <el-main class="main-content">
        <router-view />
        
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { UserFilled, Menu } from '@element-plus/icons-vue'

const collapsed = ref(false)
const router = useRouter()
const route = useRoute()
const user = ref(JSON.parse(localStorage.getItem('user') || '{}'))
const activeMenu = computed(() => route.path)

function logout() {
  localStorage.removeItem('user')
  router.push('/login')
}
</script>

<style scoped>
.sidebar {
  background: #001529;
  color: #fff;
  min-height: 100vh;
  transition: width 0.2s;
}
.logo {
  height: 60px;
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: bold;
  padding: 0 16px;
  color: #fff;
  border-bottom: 1px solid #222;
}
.header-bar {
  background: #fff;
  display: flex;
  align-items: center;
  height: 60px;
  box-shadow: 0 2px 8px #f0f1f2;
  justify-content: space-between;
  padding: 0 24px;
}
.header-title {
  flex: 1;
  font-size: 18px;
  font-weight: bold;
}
.header-user {
  display: flex;
  align-items: center;
}
.main-content {
  background: #f5f6fa;
  min-height: calc(100vh - 60px);
  padding: 24px;
}
</style> 
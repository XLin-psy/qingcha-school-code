<template>
  <el-container class="home-container">
    <!-- 顶部 header -->
    <el-header class="layout-header">
      <page-header></page-header>
    </el-header>

    <!-- 主体区域 -->
    <el-container>
      <!-- 左侧侧边栏 -->
      <el-aside width="220px" class="page-sider">
        <page-sider />
      </el-aside>

      <!-- 右侧主视图 -->
      <el-main class="main-view">
        <transition mode="out-in">
          <router-view />
        </transition>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import PageSider from "./components/PageSider/index.vue";
import PageHeader from "./components/PageHeader/index.vue";

export default {
  name: "LayoutIndex",
  components: { PageSider, PageHeader },
};
</script>

<style scoped lang="less">
.home-container {
  position: fixed;
  left: 0;
  top: 0;
  right: 0;
  bottom: 0;
  overflow: hidden;
  background-color: #f0f7ff; /* 淡蓝色背景，与侧边栏相协调 */
}

.layout-header {
  height: 80px;
  padding: 0;
  margin: 0;
  line-height: normal;
  box-shadow: 0 1px 8px rgba(30, 60, 120, 0.12);
  background-color: #fff;
  z-index: 10;
}

.page-sider {
  height: 100%;
  border-right: none;
  background-color: #e6f0fa;
}

.main-view {
  padding: 24px;
  background: linear-gradient(135deg, #f8fafc 0%, #f0f7ff 100%); /* 淡蓝色渐变背景，与系统风格协调 */
  overflow-y: auto;
  height: 100%;
  box-sizing: border-box;
  border-radius: 0;
  box-shadow: 0 0 8px rgba(30, 60, 120, 0.05);
  position: relative;
}

/* 滚动条样式优化 */
.main-view::-webkit-scrollbar {
  width: 8px;
}

.main-view::-webkit-scrollbar-track {
  background: #f5f8ff;
}

.main-view::-webkit-scrollbar-thumb {
  background: #b3d4fc;
  border-radius: 4px;
}

.main-view::-webkit-scrollbar-thumb:hover {
  background: #9ac3f8;
}

/* 动画效果优化 */
.v-leave-active {
  animation: fadeOut 0.4s linear;
}
.v-enter-active {
  animation: fadeIn 0.5s linear;
}

/* 定义淡入淡出动画 */
@keyframes fadeOut {
  0% {
    opacity: 1;
  }
  100% {
    opacity: 0;
  }
}

@keyframes fadeIn {
  0% {
    opacity: 0;
    transform: translateY(10px);
  }
  100% {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>



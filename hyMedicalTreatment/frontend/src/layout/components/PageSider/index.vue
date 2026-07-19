<template>
  <div class="sider-wrapper">
    <!-- 侧边栏标题 -->
    <div class="sider-header">
      <div class="sider-title">功能导航</div>
    </div>
    
    <el-menu
      class="el-menu-vertical-demo"
      background-color="#e6f0fa"
      text-color="#1b2a5f"
      active-text-color="#1b2a5f"
      router
      :default-active="route.path"
      :unique-opened="true"
    >
      <template v-for="(item, index) in submenuList" :key="index">
        <!-- 一级菜单（无子菜单）-->
        <el-menu-item :index="item.path" v-if="!item.children">
          <i :class="item.icon"></i>
          <span class="menu-title">{{ item.title }}</span>
        </el-menu-item>

        <!-- 一级菜单（有子菜单）-->
        <el-sub-menu :index="item.path" v-else>
          <template #title>
            <i :class="item.icon"></i>
            <span class="menu-title">{{ item.title }}</span>
          </template>

          <!-- 二级菜单 -->
          <template v-for="(i, index) in item.children" :key="index">
            <el-menu-item :index="i.path" v-if="!i.list">
              <i :class="i.icon"></i>
              <span class="menu-title">{{ i.title }}</span>
            </el-menu-item>

            <!-- 二级菜单下还有三级菜单 -->
            <el-sub-menu :index="i.path" v-if="i.list">
              <template #title>
                <i :class="i.icon"></i>
                <span class="menu-title">{{ i.title }}</span>
              </template>
              <el-menu-item
                v-for="(j, index) in i.list"
                :key="index"
                :index="j.path"
              >
                <i :class="j.icon"></i>
                <span class="menu-title">{{ j.title }}</span>
              </el-menu-item>
            </el-sub-menu>
          </template>
        </el-sub-menu>
      </template>
    </el-menu>
  </div>
</template>

<script>
import { useRoute } from "vue-router";

export default {
  name: "PageSider",
  data() {
    return {
      submenuList: [],
      // 为不同菜单项配置不同的图标
      menuIcons: {
        '首页': 'el-icon-s-home',
        '医药公司管理': 'el-icon-office-building',
        '销售地点管理': 'el-icon-location',
        '城市信息管理': 'el-icon-map-location',
        '药品信息管理': 'el-icon-medical',
        '医保政策管理': 'el-icon-document',
        '医药公司政策管理': 'el-icon-file-text',
        '医生信息管理': 'el-icon-user',
        '必备材料管理': 'el-icon-folder'
      }
    };
  },
  setup() {
    const route = useRoute();
    return { route };
  },
  methods: {
    handleMenuListData(data, arr) {
      data.forEach((datas) => {
        const menuTitle = datas.meta.title;
        // 根据标题选择合适的图标，默认使用菜单图标
        const iconClass = this.menuIcons[menuTitle] || 'el-icon-menu';
        
        arr.push({
          path: datas.path,
          title: datas.meta.title,
          icon: iconClass,
        });
      });
      return arr;
    },
  },
  mounted() {
    const menuArray = this.$store.getters.menuList.slice(2);
    if (menuArray.length > 0 && menuArray[0].children) {
      this.submenuList = this.handleMenuListData(menuArray[0].children, []);
    } else {
      this.submenuList = [];
    }
  },
  watch: {
    "$store.getters.menuList": {
      handler(newVal) {
        const menuArray = newVal.slice(2);
        if (menuArray.length > 0 && menuArray[0].children) {
          this.submenuList = this.handleMenuListData(
            menuArray[0].children,
            []
          );
        } else {
          this.submenuList = [];
        }
      },
      immediate: true,
      deep: true,
    },
  },
};
</script>

<style lang="less" scoped>
.sider-wrapper {
  width: 220px;
  height: 100%;
  background-color: #e6f0fa; /* 与头部背景色统一 */
  border-right: 1px solid #d9e8f6; /* 更柔和的边框色 */
  box-shadow: 2px 0 8px rgba(30, 60, 120, 0.05); /* 添加轻微阴影 */
  user-select: none;
  display: flex;
  flex-direction: column;
}

/* 侧边栏标题区域 */
.sider-header {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #e6f0fa, #d9e8f6);
  border-bottom: 1px solid #d9e8f6;
  margin-bottom: 8px;
}

.sider-title {
  font-size: 16px;
  font-weight: bold;
  color: #1b2a5f;
  text-align: center;
}

.el-menu {
  height: calc(100% - 60px); /* 减去标题栏高度 */
  border-right: none;
  background-color: transparent;
  color: #1b2a5f;
  overflow-y: auto;
  
  /* 自定义滚动条 */
  &::-webkit-scrollbar {
    width: 4px;
  }
  
  &::-webkit-scrollbar-track {
    background: #f0f7ff;
  }
  
  &::-webkit-scrollbar-thumb {
    background: #b3d4fc;
    border-radius: 2px;
  }
  
  &::-webkit-scrollbar-thumb:hover {
    background: #9ac3f8;
  }

  .el-menu-item,
  .el-sub-menu__title {
    font-size: 14px;
    padding-left: 16px !important; /* 更合适的内边距 */
    height: 48px;
    line-height: 48px;
    display: flex;
    align-items: center;
    justify-content: flex-start;
    transition: all 0.3s cubic-bezier(0.215, 0.61, 0.355, 1);
    border-radius: 6px;
    margin: 8px 12px; /* 增加上下边距，扩大行间距 */
    position: relative;
    overflow: hidden;
  }

  /* 菜单标题样式 */
  .menu-title {
    font-size: 14px;
    color: #1b2a5f;
    white-space: nowrap;
  }

  i {
    margin-right: 12px;
    font-size: 16px;
    color: #4d79ff;
    flex-shrink: 0;
    transition: all 0.3s ease;
  }

  /* 悬停效果 */
  .el-menu-item:hover,
  .el-sub-menu__title:hover {
    background-color: rgba(77, 121, 255, 0.1) !important;
    color: #1b2a5f !important;
    transform: translateX(3px);
    
    i {
      color: #4d79ff;
      transform: scale(1.1);
    }
  }

  /* 选中状态样式 */
  .el-menu-item.is-active {
    background-color: rgba(77, 121, 255, 0.15) !important;
    color: #4d79ff !important;
    font-weight: 600;
    box-shadow: 0 2px 8px rgba(77, 121, 255, 0.15);
    border-left: 3px solid #4d79ff;
    border-right: none !important;
    
    i {
      color: #4d79ff;
      transform: scale(1.15);
    }
    
    .menu-title {
      color: #4d79ff !important;
    }
  }
  
  /* 子菜单样式优化 */
  .el-sub-menu .el-menu {
    background-color: rgba(230, 240, 250, 0.5);
    padding: 4px 0;
    
    .el-menu-item {
      font-size: 13px;
      padding-left: 36px !important;
      
      &:hover {
        transform: translateX(2px);
      }
      
      &.is-active {
        border-left-width: 2px;
      }
    }
  }
}

</style>



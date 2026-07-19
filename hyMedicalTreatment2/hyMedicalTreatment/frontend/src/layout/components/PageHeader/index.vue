<template>
  <div class="header-container">
    <div class="main-head">
      <div class="left-section">
        <div class="user-info">
          <span class="user-label">当前用户：</span>
          <span id="username">{{ userName }}</span>
        </div>
        <div class="exit-area" @click="handleLogout" title="退出登录">
          <i class="el-icon-circle-close"></i>
          <span class="logout">退出</span>
        </div>
      </div>
      <div class="welcome-text">
        <span class="system-name">慧医数字医疗应用系统</span>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "PageHeader",
  methods: {
    handleLogout() {
      localStorage.removeItem("token");
      localStorage.removeItem("userInfo");
      this.$message.warning("已退出登录");
      this.$router.replace("/user/login");
      this.$router.go(0);
    },
    goHome() {
      this.$router.push("/");
    },
  },
  computed: {
    userName() {
      return JSON.parse(localStorage.getItem("userInfo")).realname;
    },
  },
};
</script>

<style lang="less" scoped>
.header-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 80px;
  padding: 0 32px;
  background-color: #fff; /* 白色背景，与主内容区一致 */
  box-shadow: 0 2px 8px rgba(30, 60, 120, 0.12);
  color: #1b2a5f; /* 深蓝文字 */
  user-select: none;
  border-bottom: 1px solid #d9e8f6;
}

.main-head {
  display: flex;
  align-items: center;
  width: 100%;
  max-width: 1400px;
  font-weight: 600;

  .left-section {
    display: flex;
    align-items: center;
    gap: 20px;
    margin-right: auto;
  }

  .welcome-text {
    flex: 1;
    display: flex;
    align-items: center;
    justify-content: center;
    
    .system-name {
      font-size: 22px;
      font-weight: bold;
      color: #1b2a5f;
      text-align: center;
      background: linear-gradient(135deg, #1b2a5f, #4d79ff);
      -webkit-background-clip: text;
      -webkit-text-fill-color: transparent;
      background-clip: text;
    }
  }

  .user-info {
    font-size: 14px;
    color: #1b2a5f;
    display: flex;
    align-items: center;
    gap: 8px;

    .user-label {
      font-weight: 500;
      color: #495057;
    }
    
    #username {
      padding: 4px 16px;
      background-color: #e6f0fa;
      color: #1b2a5f;
      border-radius: 16px;
      font-weight: 600;
      border: 1px solid #d9e8f6;
      box-shadow: 0 2px 6px rgba(77, 121, 255, 0.1);
      user-select: text;
      transition: all 0.3s ease;
    }
  }

  .exit-area {
    display: flex;
    align-items: center;
    cursor: pointer;
    padding: 6px 20px;
    border-radius: 20px;
    background-color: #f5f9ff;
    color: #4d79ff;
    font-size: 14px;
    font-weight: 600;
    border: 1px solid #d9e8f6;
    transition: all 0.3s cubic-bezier(0.215, 0.61, 0.355, 1);

    &:hover {
      background-color: #4d79ff;
      color: #fff;
      box-shadow: 0 4px 12px rgba(77, 121, 255, 0.3);
      transform: translateY(-1px);
    }

    &:active {
      transform: translateY(0);
      box-shadow: 0 2px 6px rgba(77, 121, 255, 0.2);
    }

    i {
      font-size: 16px;
      margin-right: 6px;
    }
  }
}
</style>




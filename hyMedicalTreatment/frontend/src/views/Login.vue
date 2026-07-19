<template>
  <div class="LoginBackground">
    <!-- 登录表单区域 -->
    <div class="LoginForm">
      <div class="big-contain">
        <!-- 顶部图片 -->
        <div class="TopImage">
          <img src="@/assets/huiyi2.png" alt="慧医logo" class="LogoImage" />
        </div>
        
        <!-- 平台名称 -->
        <div class="PlatformLogo">慧医数字医疗应用系统</div>

        <el-form :model="loginForm" ref="loginForm" status-icon>
          <div class="bform">
            <el-form-item prop="username" :rules="loginRules.usernameRules">
              <div class="InputWrapper">
                <el-icon class="icon"><User /></el-icon>
                <input
                  class="Input"
                  type="text"
                  v-model="loginForm.username"
                  autocomplete="off"
                  placeholder="用户名"
                />
              </div>
            </el-form-item>

            <el-form-item prop="password" :rules="loginRules.passwordRules">
              <div class="InputWrapper">
                <el-icon class="icon"><Lock /></el-icon>
                <input
                  class="Input"
                  type="password"
                  v-model="loginForm.password"
                  autocomplete="off"
                  placeholder="密码"
                  @keydown.enter="handleLogin('loginForm')"
                />
              </div>
            </el-form-item>

            <el-form-item>
              <button type="button" class="LoginBtn" @click="handleLogin('loginForm')">
                登录
              </button>
            </el-form-item>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
import { User, Lock } from '@element-plus/icons-vue'
import { loginRules } from "@/utils/validator";

export default {
  name: "loginVue",
  components: {
    User,
    Lock,
  },
  data() {
    return {
      loginForm: {
        username: "",
        password: "",
      },
      loginRules,
    };
  },
  methods: {
    handleLogin(formName) {
      this.$refs[formName].validate((valid) => {
        if (valid) {
          this.$store
            .dispatch("app/login", this.loginForm)
            .then(() => {
              this.$store.dispatch("app/setMenuList");
              this.$router.replace("/");
            })
            .catch(() => {
              this.$message.error("账号或密码错误");
            });
        } else {
          this.$notify.error({
            title: "错误",
            message: "请输入正确的用户名密码",
          });
          return false;
        }
      });
    },
  },
};
</script>

<style scoped>
.LoginBackground {
  background: linear-gradient(135deg, #f8fafc 0%, #e6f0fa 100%);
  width: 100vw;
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
}

.LoginForm {
  max-width: 600px;
  min-width: 400px;
  padding: 40px;
  /* 使用半透明白色背景，与周围渐变更协调 */
  background: rgba(255, 255, 255, 0.95);
  border-radius: 16px;
  /* 添加柔和阴影增强层次感 */
  box-shadow: 0 8px 32px rgba(77, 121, 255, 0.15);
  display: flex;
  flex-direction: column;
  justify-content: center;
}

/* 顶部图片样式 */
.TopImage {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.LogoImage {
  max-width: 200px;
  max-height: 120px;
  width: auto;
  height: auto;
}

.PlatformLogo {
  max-width: 450px;
  width: 100%;
  height: auto;
  margin: 0 auto 30px;
  display: block;
  font-size: 28px;
  font-weight: bold;
  /* 调整文字颜色与蓝绿背景更协调 */
  color: #1a5fb4;
  text-align: center;
  padding: 20px 0;
}

.InputWrapper {
  /* 使用与主题色相近的边框颜色 */
  border: 2px solid #89c4bb;
  border-radius: 12px;
  display: flex;
  align-items: center;
  height: 50px;
  width: 100%;
  padding: 0 16px;
  box-sizing: border-box;
  margin-bottom: 20px;
  /* 添加焦点状态样式 */
  transition: border-color 0.3s ease;
}

.InputWrapper:focus-within {
  border-color: #1a5fb4;
  box-shadow: 0 0 0 3px rgba(26, 95, 180, 0.1);
}

.icon {
  font-size: 24px;
  /* 调整图标颜色与主题色更协调 */
  color: #1a5fb4;
  margin-right: 10px;
}

.Input {
  flex: 1;
  height: 40px;
  font-size: 16px;
  color: #2c3e50;
  border: none;
  outline: none;
  background-color: transparent;
}

.Input::placeholder {
  color: #adb5bd;
}

.LoginBtn {
  /* 使用主题色作为登录按钮背景 */
  background: #1a5fb4;
  color: white;
  font-size: 16px;
  font-weight: bold;
  border: none;
  border-radius: 12px;
  width: 180px;
  height: 50px;
  margin: 20px auto 0;
  display: block;
  cursor: pointer;
  transition: background 0.3s ease, transform 0.1s ease;
}

.LoginBtn:hover {
  background: #154e8c;
}

.LoginBtn:active {
  transform: scale(0.98);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .LoginForm {
    width: 90%;
    min-width: 300px;
    margin: 0 20px;
  }
  
  .LogoImage {
    max-width: 160px;
    max-height: 100px;
  }
}
</style>

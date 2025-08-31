<template>
  <div class="register-page">
    <div class="container">
      <!-- 左侧图片区域 -->
      <div class="image-container">
        <img class="BGPicture1" src="@/assets/Picture.jpg" alt="注册背景" />
      </div>
      <!-- 右侧表单区域 -->
      <div class="form-container">
        <el-form :model="user" :rules="rules" ref="registerRef">
          <img class="BGPicture" src="@/assets/Picture3.jpg" alt="logo" style="margin-left: 153px; margin-bottom: 30px; height: 100px"/>
          <div class="title">注册账号</div>
          <el-form-item prop="username">
            <el-input prefix-icon="el-icon-user" placeholder="请输入账号" v-model="user.username"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input prefix-icon="el-icon-lock" show-password placeholder="请输入密码" v-model="user.password"></el-input>
          </el-form-item>
          <el-form-item prop="confirmPass">
            <el-input prefix-icon="el-icon-lock" show-password placeholder="请确认密码" v-model="user.confirmPass"></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" class="register-button" @click="register">注册</el-button>
          </el-form-item>
          <div class="footer-link">
            已有账号？
            <span class="link" @click="$router.push('/login')">登录</span>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>


<script>
import { apiClient } from "@/utils/request"; // 导入 apiClient

export default {
  name: "Register",
  data() {
    const validatePassword = (rule, value, callback) => {
      if (value === "") {
        callback(new Error("请输入确认密码"));
      } else if (value !== this.user.password) {
        callback(new Error("两次输入的密码不一致"));
      } else {
        callback();
      }
    };
    return {
      user: {
        username: "",
        password: "",
        confirmPass: "",
      },
      rules: {
        username: [{ required: true, message: "请输入账号", trigger: "blur" }],
        password: [{ required: true, message: "请输入密码", trigger: "blur" }],
        confirmPass: [{ validator: validatePassword, trigger: "blur" }],
      },
    };
  },
  // register.vue (前端)
  methods: {
    register() {
      this.$refs.registerRef.validate((valid) => {
        if (valid) {
          const { username, password, confirmPass } = this.user;
          apiClient.post("/register", { username, password, confirmPass }).then((res) => {
            if (res.code === "200") {
              this.$router.push("/login");
              this.$message.success("注册成功");
            } else {
              this.$message.error(res.msg || "注册失败");
            }
          }).catch((error) => {
            console.error("注册请求失败:", error);
            this.$message.error("注册请求失败，请稍后重试");
          });
        }
      });
    },
  },
};
</script>


<style scoped>
.register-page {
  width: 100vw;
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: white;
}

.BGPicture1 {
  width: 100%; /* 强制宽度 */
  height: auto; /* 自动调整高度，保持比例 */
  border-radius: 0; /* 强制去掉圆角 */
  object-fit: cover; /* 防止拉伸 */
}

.container {
  display: flex;
  width: 80%;
  max-width: 1200px;
  height: 80%;
  background-color: white;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.image-container {
  flex: 1.6;
  display: flex;
  justify-content: center;
  align-items: center;
}

.image-container img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.title2{
  font-size: 27px;
  text-align: center;
  font-weight: bold;
  color: #000c17;
  margin-bottom: 20px;
}

.form-container {
  flex: 1;
  padding: 40px;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.title {
  font-size: 24px;
  font-weight: bold;
  text-align: center;
  margin-bottom: 20px;
}

.register-button {
  width: 100%;
  font-size: 16px;
  background-color: #FF8D18;
  border-color: #FF8D18;
}

.footer-link {
  text-align: center;
  margin-top: 10px;
  font-size: 14px;
}

.link {
  color: #FF8D18;
  cursor: pointer;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .container {
    flex-direction: column;
    height: auto;
  }

  .image-container {
    height: 200px;
  }

  .form-container {
    padding: 20px;
  }
}
</style>

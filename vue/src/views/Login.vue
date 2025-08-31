<template>
  <div class="login-page">
    <div class="container">
      <!-- 左侧图片区域 -->
      <div class="image-container">
        <img class="BGPicture" src="@/assets/Picture.jpg" alt="登录背景" />
      </div>
      <!-- 右侧表单区域 -->
      <div class="form-container">
        <el-form :model="user" :rules="rules" ref="loginRef">
          <img class="BGPicture2" src="@/assets/Picture3.jpg" alt="logo" style="margin-left: 137px; margin-bottom: 30px; height: 100px"/>
          <div class="title">登录账号</div>
          <el-form-item prop="username">
            <el-input prefix-icon="el-icon-user" placeholder="请输入账号" v-model="user.username"></el-input>
          </el-form-item>
          <el-form-item prop="password">
            <el-input prefix-icon="el-icon-lock" show-password placeholder="请输入密码" v-model="user.password"></el-input>
          </el-form-item>
          <el-form-item prop="code">
            <div class="code-input">
              <el-input placeholder="请输入验证码" v-model="user.code"></el-input>
              <valid-code @update:value="getCode" />
            </div>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" class="login-button" @click="login">登录</el-button>
          </el-form-item>
          <div class="footer-links">
            <span>还没有账号？
              <span class="link" @click="$router.push('/register')">注册</span>
            </span>
            <span class="link" @click="handleForgetPass">忘记密码</span>
          </div>
        </el-form>
      </div>
    </div>
    <!-- 忘记密码弹窗 -->
    <el-dialog title="忘记密码" :visible.sync="forgetPassword" width="400px">
      <el-form :model="forgetUserForm" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="forgetUserForm.username" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="forgetUserForm.phone" placeholder="请输入手机号"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="forgetPassword = false">取消</el-button>
        <el-button type="primary" @click="resetPassword">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>


<script>
import ValidCode from "@/components/ValidCode.vue";
import { apiClient } from "@/utils/request"; // 导入 apiClient

export default {
  name: "Login",
  components: {
    ValidCode,
  },
  data() {
    return {
      forgetUserForm: {},
      forgetPassword: false,
      code: "",
      user: {
        username: "",
        password: "",
        code: "",
      },
      rules: {
        username: [{ required: true, message: "请输入账号", trigger: "blur" }],
        password: [{ required: true, message: "请输入密码", trigger: "blur" }],
        code: [{ required: true, message: "请输入验证码", trigger: "blur" }],
      },
    };
  },
  methods: {
    handleForgetPass() {
      this.forgetUserForm = {};
      this.forgetPassword = true;
    },
    resetPassword() {
      apiClient.put("/password", this.forgetUserForm).then((res) => {
        if (res.code === "200") {
          this.$message.success("密码已重置为123");
          this.forgetPassword = false;
        } else {
          this.$message.error(res.msg || "密码重置失败");
        }
      });
    },
    getCode(code) {
      this.code = code;
    },
    login() {
      this.$refs.loginRef.validate((valid) => {
        if (valid) {
          apiClient.post("/login", this.user).then((res) => {
            if (res.code === "200") {
              localStorage.setItem("honey-user", JSON.stringify(res.data));
              this.$router.push("/");
              this.$message.success(res.msg || "登录成功");
            } else {
              this.$message.error(res.msg || "登录失败");
            }
          }).catch((error) => {
            console.error("登录请求失败:", error);
            this.$message.error("登录请求失败，请稍后重试");
          });
        }
      });
    },
    mounted() {
      const bgPicture = document.querySelector('.BGPicture');
      if (bgPicture) {
        bgPicture.style.borderRadius = '0'; // 确保图片无圆角
        bgPicture.style.objectFit = 'cover'; // 防止拉伸
      }
    }

  },
};
</script>
<style scoped>

.login-page {
  width: 100vw;
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: white; /* Change to white background */
}

.BGPicture {
  width: 100%; /* 强制宽度 */
  height: auto; /* 自动调整高度，保持比例 */
  border-radius: 0; /* 强制去掉圆角 */
  object-fit: cover; /* 防止拉伸 */
}

.BGPicture2 {
  margin-right: 50px;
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
  flex: 1.8;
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

.code-input {
  display: flex;
  align-items: center;
  gap: 10px;
}

.login-button {
  width: 100%;
  font-size: 16px;
  background-color: #FF8D18;
  border-color: #FF8D18;
}

.footer-links {
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
  font-size: 14px;
}

.link {
  color: #FF8D18;
  cursor: pointer;
}

/* Responsive Design */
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

  .footer-links {
    flex-direction: column;
    align-items: center;
    gap: 10px;
  }
}
</style>

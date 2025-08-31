<script>
import { apiClient } from "@/utils/request";

export default {
  name: "password",
  data(){
    return{
      user: JSON.parse(localStorage.getItem('honey-user') || '{}'),
      form: {
        password: '',
        newPassword: '',
        confirmPassword: '',
      },
      rules: {
        password: [
          { required: true, message: '请输入原始密码', trigger: 'blur' },
        ],
        newPassword: [
          { required: true, message: '请输入新密码', trigger: 'blur' },
        ],
        confirmPassword: [
          { required: true, message: '请确认新密码', trigger: 'blur' },
          { validator: this.validateConfirmPassword, trigger: 'blur' }
        ],
      }
    }
  },
  methods: {
    validateConfirmPassword(rule, value, callback) {
      if (value !== this.form.newPassword) {
        callback(new Error('两次输入的新密码不一致'));
      } else {
        callback();
      }
    },
// 修改后的 update 方法
    update(){
      this.$refs.formRef.validate((valid) => {
        if(valid){
          // 正确更新用户密码
          this.user.password = this.form.newPassword;

          // 定义要发送的更新数据
          let updateData = { ...this.user };

          apiClient.put('/user/update', updateData).then(res => { // 使用 apiClient.put
            if(res.code === '200'){
              this.$message.success(res.msg || '更新成功');
              // 更新 localStorage 中的用户信息
              localStorage.setItem('honey-user', JSON.stringify(this.user));
              console.log('Updated localStorage user:', this.user);
            } else {
              this.$message.error(res.msg || '更新失败');
            }
          }).catch(error => {
            console.error('更新失败:', error);
            this.$message.error('更新失败，请稍后重试');
          });
        }
      })
    }
  }
}
</script>

<template>
  <div>
    <el-card>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px" style="padding: 20px">
        <el-form-item label="原始密码" prop="password">
          <el-input
              type="password"
              v-model="form.password"
              placeholder="请输入原始密码"
              show-password
          ></el-input>
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <el-input
              type="password"
              v-model="form.newPassword"
              placeholder="请输入新密码"
              show-password
          ></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input
              type="password"
              v-model="form.confirmPassword"
              placeholder="请确认新密码"
              show-password
          ></el-input>
        </el-form-item>
        <div style="text-align: center; margin-top: 20px">
          <el-button type="primary" @click="update">确认</el-button>
        </div>
      </el-form>
    </el-card>
  </div>
</template>


<style scoped>

</style>
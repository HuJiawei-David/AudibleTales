<!-- user.vue -->
<template>
  <div>
    <el-card>
      <div slot="header" class="clearfix">
        <span>用户信息</span>
      </div>
      <div>
        <el-table :data="users" style="width: 100%">
          <el-table-column prop="id" label="ID" width="180"></el-table-column>
          <el-table-column prop="username" label="用户名" width="180"></el-table-column>
          <el-table-column prop="name" label="姓名" width="180"></el-table-column>
          <el-table-column prop="address" label="地址" width="250"></el-table-column>
          <!-- 根据需要添加更多列 -->
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script>
import { apiClient } from "@/utils/request";

export default {
  name: "user",
  data(){
    return{
      user: JSON.parse(localStorage.getItem('honey-user') || '{}'),
      users: []  // 定义 users
    }
  },
  mounted(){
    // 仅管理员可以访问，因此无需额外检查
    this.fetchUsers();
  },
  methods: {
    fetchUsers(){
      apiClient.get('/user/select/all').then(res => {
        if(res.code === '200'){
          this.users = res.data;  // 赋值 users
        } else {
          this.$message.error(res.msg);
        }
      }).catch(error => {
        console.error('获取用户数据失败:', error);
        this.$message.error('获取用户数据失败，请稍后重试');
      });
    }
  }
}
</script>

<template>
  <div>
    <el-card>
      <div slot="header" class="clearfix">
        <span>渲染用户的数据</span>
      </div>
      <div>
        <el-table :data="users">
          <el-table-column label="ID" prop="id"></el-table-column>
          <el-table-column label="用户名" prop="username"></el-table-column>
          <el-table-column label="姓名" prop="name"></el-table-column>
          <el-table-column label="地址" prop="address"></el-table-column>
        </el-table>
      </div>
    </el-card>
  </div>
</template>


<style scoped>

</style>
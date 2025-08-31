<template>
  <div>
    <el-container>
      <el-aside  style="min-height: 100vh; min-width: 5vh; background-color: #FF8D18;">
        <!-- Updated logo style -->
        <div style="height: 60px; line-height: 60px; color: white; display: flex; align-items: center; justify-content: center">
          <img src="@/assets/logo.jpg" alt="" style="width: 40px; height: 40px; border-radius: 50%; margin-left: -20px">
          <div style="margin-left: 50px" v-show="!isCollapsed">
            <div class="title">小豆包故事屋</div>
            <div class="sub-title">XIAODOUBAO LIBRARY</div>
          </div>
        </div>

        <el-menu
            :collapse="isCollapsed"
            :collapse-transition="false"
            router
            background-color="#FF8D18"
            text-color="rgba(255, 255, 255, 0.65)"
            active-text-color="#000"
        style="border: none"
        :default-active="$route.path"
        >
        <el-menu-item index="/home">
          <i class="el-icon-s-home"></i>
          <span slot="title">系统首页</span>
        </el-menu-item>
        <el-submenu index="info" v-if="user.role === 'admin'">
          <template slot="title">
            <i class="el-icon-menu"></i>
            <span>信息管理</span>
          </template>
          <el-menu-item index="/user">用户信息</el-menu-item>
        </el-submenu>
        </el-menu>
      </el-aside>

      <el-container>
        <el-header>
          <i class="el-icon-menu" style="font-size: 26px; margin-right: 7px" @click="handleCollapse"></i>
          <el-breadcrumb separator-class="el-icon-arrow-right" style="margin-left: 20px">
            <el-breadcrumb-item :to="{ path: '/' }">主页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ $route.meta.name }}</el-breadcrumb-item>
          </el-breadcrumb>

          <div style="flex: 1; width: 0; display: flex; align-items: center; justify-content: flex-end">
            <el-dropdown placement="bottom">
              <div style="display: flex; align-items: center; cursor: default">
                <img :src="user.avatar" alt="" style="width: 43px; height: 40px; border-radius: 50%">
                <span style="margin-left: 5px">{{ user.name }}</span>
              </div>
              <el-dropdown-menu slot="dropdown">
                <el-dropdown-item @click.native="$router.push('/person')">个人信息</el-dropdown-item>
                <el-dropdown-item @click.native="$router.push('/password')">修改密码</el-dropdown-item>
                <el-dropdown-item @click.native="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </el-dropdown>
          </div>
        </el-header>

        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
import request from '@/utils/request';

export default {
  name: 'Manager',
  data() {
    return {
      isCollapsed: false,
      asideWidth: '200px', // Initial width
      users: [],
      user: JSON.parse(localStorage.getItem('honey-user') || '{}') // Fetch user data
    };
  },
  mounted() {
    console.log('当前用户信息:', this.user); // Debugging output
    if (this.user.role === 'admin') {
      this.fetchUsers();
    }
  },
  methods: {
    handleCollapse() {
      this.isCollapsed = !this.isCollapsed;
      this.asideWidth = this.isCollapsed ? '64px' : '200px';
      console.log('isCollapsed:', this.isCollapsed); // Debugging output
      console.log('asideWidth:', this.asideWidth); // Debugging output
    },
    logout() {
      localStorage.removeItem('honey-user');
      this.$router.push('/login');
    },
    fetchUsers() {
      request
          .get('/user/select/all')
          .then(res => {
            if (res.code === '200') {
              this.users = res.data;
            } else {
              this.$message.error(res.msg);
            }
          })
          .catch(error => {
            console.error('获取用户数据失败:', error);
            this.$message.error('获取用户数据失败，请稍后重试');
          });
    }
  }
};
</script>

<style>
/* Make logo circular */
img {
  border-radius: 50%;
}

.title{
  margin-top: 5px;
  margin-left: -25px;
  font-size: 15px;
}

.sub-title{
  margin-left: -25px;
  margin-top: -40px;
  font-size: 10px;
}

.el-menu-item.is-active {
  background-color: #fff !important; /* White background for active items */
  color: #000 !important; /* Black text for active items */
  border-radius: 5px;
  margin: 4px 4px 4px 4px;
}

.el-menu-item:hover,
.el-submenu__title:hover {
  color: black !important;
}

.el-submenu__title:hover i {
  color: black !important;
}

.el-menu-item {
  height: 40px;
  line-height: 40px;
  margin: 4px;
}

.el-submenu__title {
  margin: 4px !important;
  height: 40px !important;
  line-height: 40px !important;
}

.el-aside {
  transition: width 0.3s;
}

.el-header {
  box-shadow: 2px 0 6px rgba(0, 21, 41, 0.35);
  display: flex;
  align-items: center;
}
</style>


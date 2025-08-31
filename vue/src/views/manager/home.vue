<template>
  <div>
    <div
        style="box-shadow: 0 0 5px rgba(0, 0, 0, 1); padding: 10px 20px; border-radius: 5px; margin-bottom: 10px"
    >
      你好，{{ user.name }}，祝你开心每一天
    </div>
    <div style="display: flex; flex-direction: column;">
      <el-card
          v-for="story in stories"
          :key="story.id"
          style="margin-bottom: 20px"
      >
        <div slot="header" class="clearfix">
          <span>{{ story.title }}</span>
          <!-- 仅管理员可见 -->
          <el-button
              v-if="user.role === 'admin'"
              size="mini"
              type="danger"
              style="float: right"
              @click="deleteAudio(story.id)"
          >删除音频</el-button>
        </div>
        <div>
          <p>{{ story.description }}</p>
          <audio v-if="story.audioFileId" controls :src="`http://localhost:9090/posts/audio/${story.id}`"></audio>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
import { apiClient } from '@/utils/request';

export default {
  data() {
    return {
      user: JSON.parse(localStorage.getItem('honey-user') || '{}'),
      stories: [],
    };
  },
  mounted() {
    this.fetchStories();
  },
  methods: {
    fetchStories() {
      apiClient.get('/posts/all').then(res => {
        if (res.code === '200') {
          this.stories = res.data;
        } else {
          this.$message.error(res.msg);
        }
      }).catch(err => {
        console.error('获取故事失败:', err);
        this.$message.error('获取故事失败，请稍后重试');
      });
    },
    deleteAudio(id) {
      this.$confirm('确认删除该音频吗？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }).then(() => {
        apiClient.delete(`/posts/audio/${id}`).then(res => {
          if (res.code === '200') {
            this.$message.success('删除成功');
            this.fetchStories(); // 重新加载数据
          } else {
            this.$message.error(res.msg);
          }
        }).catch(err => {
          console.error('删除音频失败:', err);
          this.$message.error('删除失败，请稍后重试');
        });
      }).catch(() => {
        this.$message.info('取消删除');
      });
    },
  },
};
</script>

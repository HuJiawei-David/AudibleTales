// request.js
import axios from 'axios';

// Axios 实例用于后端（端口9090）
const apiClient = axios.create({
    baseURL: 'http://localhost:9090', // 后端地址
    timeout: 30000,
});

// 请求拦截器
apiClient.interceptors.request.use(
    (config) => {
        if (!config.headers['Content-Type']) {
            config.headers['Content-Type'] = 'application/json;charset=utf-8';
        }

        let user = JSON.parse(localStorage.getItem('honey-user') || '{}');

        if (user && user.token) {
            config.headers['token'] = user.token; // 设置 token
        }

        return config;
    },
    (error) => {
        console.error('API Error:', error);
        return Promise.reject(error);
    }
);

// 响应拦截器
apiClient.interceptors.response.use(
    (response) => {
        if (response.data && (response.data.code === '200' || response.data.code === 200)) {
            return response.data;
        } else {
            return Promise.reject(response.data || 'error');
        }
    },
    (error) => {
        console.error('API Error:', error);
        return Promise.reject(error);
    }
);

export { apiClient };

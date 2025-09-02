<template>  
  <div class="register-container">  
    <div class="register-card">  
      <h1 class="register-title">用户注册</h1>  
      <form @submit.prevent="handleRegister">  
        <div class="form-group">  
          <input   
            v-model="username"  
            type="text"   
            class="form-control"   
            placeholder="用户名 (3-20个字符)"   
            required  
            @input="clearMessages"  
          />  
          <div v-if="usernameError" class="field-error">{{ usernameError }}</div>  
        </div>  
          
        <div class="form-group">  
          <input   
            v-model="email"  
            type="email"   
            class="form-control"   
            placeholder="邮箱地址"   
            required  
            @input="clearMessages"  
          />  
          <div v-if="emailError" class="field-error">{{ emailError }}</div>  
        </div>  
          
        <div class="form-group">  
          <input   
            v-model="password"  
            type="password"   
            class="form-control"   
            placeholder="密码 (至少6个字符)"   
            required  
            @input="clearMessages"  
          />  
          <div v-if="passwordError" class="field-error">{{ passwordError }}</div>  
        </div>  
          
        <div class="form-group">  
          <input   
            v-model="confirmPassword"  
            type="password"   
            class="form-control"   
            placeholder="确认密码"   
            required  
            @input="clearMessages"  
          />  
          <div v-if="confirmPasswordError" class="field-error">{{ confirmPasswordError }}</div>  
        </div>  
          
        <!-- 错误信息显示 -->  
        <div v-if="errorMessage" class="error-message">  
          {{ errorMessage }}  
        </div>  
          
        <!-- 成功信息显示 -->  
        <div v-if="successMessage" class="success-message">  
          {{ successMessage }}  
        </div>  
          
        <button type="submit" class="register-btn" :disabled="loading">  
          {{ loading ? '注册中...' : '注 册' }}  
        </button>  
      </form>  
        
      <div class="login-link">  
        <p>已有账号？<router-link to="/">立即登录</router-link></p>  
      </div>  
    </div>  
  </div>  
</template>  
  
<script>  
import { authService } from '@/services';  
import { validationUtils } from '@/services/utils';  
  
export default {  
  name: 'Register',  
  data() {  
    return {  
      username: '',  
      email: '',  
      password: '',  
      confirmPassword: '',  
      loading: false,  
      errorMessage: '',  
      successMessage: '',  
      usernameError: '',  
      emailError: '',  
      passwordError: '',  
      confirmPasswordError: ''  
    }  
  },  
  methods: {  
    async handleRegister() {  
      // 清除之前的错误信息  
      this.clearMessages();  
        
      // 表单验证  
      if (!this.validateForm()) {  
        return;  
      }  
        
      this.loading = true;  
        
      try {  
        const result = await authService.register(this.username, this.password, this.email);  
          
        if (result.success) {  
          this.successMessage = result.message || '注册成功！请登录';  
          // 清空表单  
          this.resetForm();  
          // 3秒后跳转到登录页  
          setTimeout(() => {  
            this.$router.push('/');  
          }, 3000);  
        } else {  
          this.errorMessage = result.message || '注册失败';  
        }  
      } catch (error) {  
        console.error('注册错误:', error);  
        this.errorMessage = error.message || '网络请求失败';  
      } finally {  
        this.loading = false;  
      }  
    },  
      
    validateForm() {  
      let isValid = true;  
        
      // 验证用户名  
      if (!validationUtils.validateUsername(this.username)) {  
        this.usernameError = '用户名长度必须在3-20个字符之间';  
        isValid = false;  
      }  
        
      // 验证邮箱  
      if (!validationUtils.validateEmail(this.email)) {  
        this.emailError = '请输入有效的邮箱地址';  
        isValid = false;  
      }  
        
      // 验证密码  
      if (!validationUtils.validatePassword(this.password)) {  
        this.passwordError = '密码长度至少6个字符';  
        isValid = false;  
      }  
        
      // 验证确认密码  
      if (this.password !== this.confirmPassword) {  
        this.confirmPasswordError = '两次输入的密码不一致';  
        isValid = false;  
      }  
        
      return isValid;  
    },  
      
    clearMessages() {  
      this.errorMessage = '';  
      this.successMessage = '';  
      this.usernameError = '';  
      this.emailError = '';  
      this.passwordError = '';  
      this.confirmPasswordError = '';  
    },  
      
    resetForm() {  
      this.username = '';  
      this.email = '';  
      this.password = '';  
      this.confirmPassword = '';  
    }  
  }  
}  
</script>  
  
<style scoped>  
/* 复用登录页面的样式，并添加注册特定样式 */  
.register-container {  
  display: flex;  
  justify-content: center;  
  align-items: center;  
  min-height: 100vh;  
  background: url('http://58.250.74.98:17730/static/img/background.68ff496.png') no-repeat center center fixed;  
  background-size: cover;  
  padding: 20px;  
}  
  
.register-card {  
  background: rgba(255, 255, 255, 0.95);  
  padding: 40px;  
  border-radius: 8px;  
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);  
  width: 100%;  
  max-width: 400px;  
}  
  
.register-title {  
  text-align: center;  
  margin-bottom: 30px;  
  color: #333;  
  font-size: 24px;  
}  
  
.form-group {  
  margin-bottom: 20px;  
}  
  
.form-control {  
  width: 100%;  
  padding: 12px;  
  border: 1px solid #ddd;  
  border-radius: 4px;  
  font-size: 14px;  
}  
  
.field-error {  
  color: #f56565;  
  font-size: 12px;  
  margin-top: 5px;  
}  
  
.error-message {  
  background-color: #fed7d7;  
  color: #c53030;  
  padding: 10px;  
  border-radius: 4px;  
  margin-bottom: 15px;  
  text-align: center;  
}  
  
.success-message {  
  background-color: #c6f6d5;  
  color: #2f855a;  
  padding: 10px;  
  border-radius: 4px;  
  margin-bottom: 15px;  
  text-align: center;  
}  
  
.register-btn {  
  width: 100%;  
  padding: 12px;  
  background-color: #4299e1;  
  color: white;  
  border: none;  
  border-radius: 4px;  
  font-size: 16px;  
  cursor: pointer;  
}  
  
.register-btn:disabled {  
  background-color: #a0aec0;  
  cursor: not-allowed;  
}  
  
.login-link {  
  text-align: center;  
  margin-top: 20px;  
}  
  
.login-link a {  
  color: #4299e1;  
  text-decoration: none;  
}  
</style>
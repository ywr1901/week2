<template>
  <div class="note-editor-container">
    <div class="editor-header">
      <button @click="goBack" class="back-btn">← 返回</button>
      <div class="editor-actions">
        <button @click="saveNote" class="save-btn" :disabled="loading">
          {{ loading ? '保存中...' : '保存' }}
        </button>
      </div>
    </div>
    
    <div class="editor-content">
      <input 
        v-model="note.title" 
        type="text" 
        class="title-input" 
        placeholder="请输入标题..."
        @input="clearMessages"
      />
      
      <textarea 
        v-model="note.content" 
        class="content-textarea" 
        placeholder="开始记录你的想法..."
        @input="clearMessages"
      ></textarea>
    </div>
    
    <div v-if="errorMessage" class="error-message">
      {{ errorMessage }}
    </div>
    
    <div v-if="successMessage" class="success-message">
      {{ successMessage }}
    </div>
  </div>
</template>

<script>
import { noteService } from '@/services';
import { validationUtils } from '@/services/utils';

export default {
  name: 'NoteEditor',
  data() {
    return {
      note: {
        id: null,
        title: '',
        content: ''
      },
      loading: false,
      errorMessage: '',
      successMessage: '',
      isEditMode: false
    }
  },
  async mounted() {
    const noteId = this.$route.params.id;
    if (noteId) {
      this.isEditMode = true;
      await this.loadNote(noteId);
    }
  },
  methods: {
    async loadNote(id) {
      this.loading = true;
      const result = await noteService.getNoteById(id);
      if (result.success) {
        this.note = result.data;
      } else {
        this.errorMessage = result.message;
      }
      this.loading = false;
    },
    
    async saveNote() {
      this.clearMessages();
      
      // 验证表单
      if (!this.validateForm()) {
        return;
      }
      
      this.loading = true;
      
      try {
        let result;
        if (this.isEditMode) {
          result = await noteService.updateNote(this.note);
        } else {
          result = await noteService.createNote({
            title: this.note.title,
            content: this.note.content
          });
        }
        
        if (result.success) {
          this.successMessage = result.message;
          setTimeout(() => {
            this.$router.push('/notes');
          }, 1500);
        } else {
          this.errorMessage = result.message;
        }
      } catch (error) {
        this.errorMessage = error.message || '保存失败';
      } finally {
        this.loading = false;
      }
    },
    
    validateForm() {
      if (!this.note.title.trim()) {
        this.errorMessage = '请输入标题';
        return false;
      }
      
      if (!validationUtils.validateNoteContent(this.note.content)) {
        this.errorMessage = '请输入笔记内容';
        return false;
      }
      
      return true;
    },
    
    clearMessages() {
      this.errorMessage = '';
      this.successMessage = '';
    },
    
    goBack() {
      this.$router.push('/notes');
    }
  }
}
</script>

<style scoped>
.note-editor-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
  min-height: 100vh;
  background-color: #f5f5f5;
}

.editor-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding: 15px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.back-btn {
  background: none;
  border: 1px solid #ddd;
  padding: 8px 16px;
  border-radius: 4px;
  cursor: pointer;
  color: #666;
}

.back-btn:hover {
  background-color: #f5f5f5;
}

.editor-actions {
  display: flex;
  gap: 10px;
}

.save-btn {
  background-color: #409eff;
  color: white;
  border: none;
  padding: 8px 20px;
  border-radius: 4px;
  cursor: pointer;
}

.save-btn:hover:not(:disabled) {
  background-color: #66b1ff;
}

.save-btn:disabled {
  background-color: #a0aec0;
  cursor: not-allowed;
}

.editor-content {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.title-input {
  width: 100%;
  border: none;
  padding: 20px;
  font-size: 24px;
  font-weight: 600;
  outline: none;
  border-bottom: 1px solid #eee;
}

.title-input::placeholder {
  color: #ccc;
}

.content-textarea {
  width: 100%;
  border: none;
  padding: 20px;
  min-height: 500px;
  font-size: 16px;
  line-height: 1.6;
  outline: none;
  resize: vertical;
  font-family: inherit;
}

.content-textarea::placeholder {
  color: #ccc;
}

.error-message {
  background-color: #fed7d7;
  color: #c53030;
  padding: 12px;
  border-radius: 4px;
  margin-top: 15px;
  text-align: center;
}

.success-message {
  background-color: #c6f6d5;
  color: #2f855a;
  padding: 12px;
  border-radius: 4px;
  margin-top: 15px;
  text-align: center;
}
</style>
```

## 缺失的CSS部分

您的代码在 `.editor-header` 的 `display` 属性后被截断了。<cite/> 完整的CSS样式包括：

1. **容器和布局样式** - 设置编辑器的整体布局和背景
2. **头部样式** - 返回按钮和保存按钮的样式
3. **编辑区域样式** - 标题输入框和内容文本域的样式
4. **消息提示样式** - 错误和成功消息的显示样式

## Notes

完整的 `NoteEditor.vue` 组件现在包含了所有必要的功能和样式，支持新建和编辑两种模式，具有完整的表单验证和用户反馈机制。样式设计简洁现代，与整体应用保持一致。<cite/>
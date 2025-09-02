<template>  
  <div class="note-detail-container">  
    <div class="detail-header">  
      <button @click="goBack" class="back-btn">← 返回</button>  
      <div class="detail-actions">  
        <button @click="editNote" class="edit-btn">编辑</button>  
        <button @click="deleteNote" class="delete-btn">删除</button>  
      </div>  
    </div>  
      
    <div v-if="loading" class="loading">加载中...</div>  
      
    <div v-else-if="note" class="note-content">  
      <h1 class="note-title">{{ note.title }}</h1>  
      <div class="note-meta">  
        <span class="note-date">创建时间：{{ formatDate(note.createTime) }}</span>  
        <span class="note-date">更新时间：{{ formatDate(note.updateTime) }}</span>  
      </div>  
      <div class="note-body">{{ note.content }}</div>  
    </div>  
      
    <div v-else class="error-state">  
      <p>笔记不存在或已被删除</p>  
    </div>  
  </div>  
</template>  
  
<script>  
import { noteService } from '@/services';  
  
export default {  
  name: 'NoteDetail',  
  data() {  
    return {  
      note: null,  
      loading: true  
    }  
  },  
  async mounted() {  
    await this.loadNote();  
  },  
  methods: {  
    async loadNote() {  
      this.loading = true;  
      const noteId = this.$route.params.id;  
      const result = await noteService.getNoteById(noteId);  
        
      if (result.success) {  
        this.note = result.data;  
      } else {  
        console.error(result.message);  
      }  
      this.loading = false;  
    },  
      
    goBack() {  
      this.$router.push('/notes');  
    },  
      
    editNote() {  
      this.$router.push(`/notes/${this.note.id}/edit`);  
    },  
      
    async deleteNote() {  
      if (confirm('确定要删除这篇笔记吗？')) {  
        const result = await noteService.deleteNote(this.note.id);  
        if (result.success) {  
          this.$router.push('/notes');  
        } else {  
          console.error(result.message);  
        }  
      }  
    },  
      
    formatDate(dateString) {  
      if (!dateString) return '';  
      const date = new Date(dateString);  
      return date.toLocaleDateString('zh-CN', {  
        year: 'numeric',  
        month: '2-digit',  
        day: '2-digit',  
        hour: '2-digit',  
        minute: '2-digit'  
      });  
    }  
  }  
}  
</script>  
  
<style scoped>  
.note-detail-container {  
  max-width: 800px;  
  margin: 0 auto;  
  padding: 20px;  
  min-height: 100vh;  
}  
  
.detail-header {  
  display: flex;  
  justify-content: space-between;  
  align-items: center;  
  margin-bottom: 30px;  
  padding-bottom: 15px;  
  border-bottom: 1px solid #eee;  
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
  
.detail-actions {  
  display: flex;  
  gap: 10px;  
}  
  
.edit-btn, .delete-btn {  
  padding: 8px 16px;  
  border: none;  
  border-radius: 4px;  
  cursor: pointer;  
  font-size: 14px;  
}  
  
.edit-btn {  
  background-color: #409eff;  
  color: white;  
}  
  
.edit-btn:hover {  
  background-color: #66b1ff;  
}  
  
.delete-btn {  
  background-color: #f56c6c;  
  color: white;  
}  
  
.delete-btn:hover {  
  background-color: #f78989;  
}  
  
.loading {  
  text-align: center;  
  padding: 50px;  
  color: #666;  
}  
  
.error-state {  
  text-align: center;  
  padding: 50px;  
  color: #666;  
}  
  
.note-content {  
  background: white;  
  padding: 30px;  
  border-radius: 8px;  
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);  
}  
  
.note-title {  
  margin: 0 0 20px 0;  
  color: #333;  
  font-size: 28px;  
  font-weight: 600;  
  line-height: 1.3;  
}  
  
.note-meta {  
  display: flex;  
  gap: 20px;  
  margin-bottom: 30px;  
  padding-bottom: 15px;  
  border-bottom: 1px solid #f0f0f0;  
}  
  
.note-date {  
  color: #999;  
  font-size: 14px;  
}  
  
.note-body {  
  color: #333;  
  font-size: 16px;  
  line-height: 1.6;  
  white-space: pre-wrap;  
}  
</style>

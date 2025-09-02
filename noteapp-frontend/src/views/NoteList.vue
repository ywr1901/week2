<template>  
  <div class="note-list-container">  
    <div class="header">  
      <h1>我的笔记</h1>  
      <button @click="createNewNote" class="create-btn">新建笔记</button>  
    </div>  
      
    <div v-if="loading" class="loading">加载中...</div>  
      
    <div v-else-if="notes.length === 0" class="empty-state">  
      <p>还没有笔记，点击"新建笔记"开始记录吧！</p>  
    </div>  
      
    <div v-else class="notes-grid">  
      <div   
        v-for="note in notes"   
        :key="note.id"   
        class="note-card"  
        @click="viewNote(note.id)"  
      >  
        <h3 class="note-title">{{ note.title }}</h3>  
        <p class="note-preview">{{ getPreview(note.content) }}</p>  
        <div class="note-meta">  
          <span class="note-date">{{ formatDate(note.updateTime) }}</span>  
          <div class="note-actions">  
            <button @click.stop="editNote(note.id)" class="edit-btn">编辑</button>  
            <button @click.stop="deleteNote(note.id)" class="delete-btn">删除</button>  
          </div>  
        </div>  
      </div>  
    </div>  
  </div>  
</template>  
  
<script>  
import { noteService } from '@/services/noteService';  
  
export default {  
  name: 'NoteList',  
  data() {  
    return {  
      notes: [],  
      loading: true  
    }  
  },  
  async mounted() {  
    await this.loadNotes();  
  },  
  methods: {  
    async loadNotes() {  
      this.loading = true;  
      const result = await noteService.getNotes();  
      if (result.success) {  
        this.notes = result.data;  
      } else {  
        this.$message.error(result.message);  
      }  
      this.loading = false;  
    },  
      
    createNewNote() {  
      this.$router.push('/notes/create');  
    },  
      
    viewNote(id) {  
      this.$router.push(`/notes/${id}`);  
    },  
      
    editNote(id) {  
      this.$router.push(`/notes/${id}/edit`);  
    },  
      
    async deleteNote(id) {  
      if (confirm('确定要删除这篇笔记吗？')) {  
        const result = await noteService.deleteNote(id);  
        if (result.success) {  
          this.$message.success(result.message);  
          await this.loadNotes();  
        } else {  
          this.$message.error(result.message);  
        }  
      }  
    },  
      
    getPreview(content) {  
      return content.length > 100 ? content.substring(0, 100) + '...' : content;  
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
.note-list-container {  
  max-width: 1200px;  
  margin: 0 auto;  
  padding: 20px;  
}  
  
.header {  
  display: flex;  
  justify-content: space-between;  
  align-items: center;  
  margin-bottom: 30px;  
}  
  
.header h1 {  
  color: #333;  
  margin: 0;  
}  
  
.create-btn {  
  background-color: #409eff;  
  color: white;  
  border: none;  
  padding: 10px 20px;  
  border-radius: 4px;  
  cursor: pointer;  
  font-size: 14px;  
}  
  
.create-btn:hover {  
  background-color: #66b1ff;  
}  
  
.loading {  
  text-align: center;  
  padding: 50px;  
  color: #666;  
}  
  
.empty-state {  
  text-align: center;  
  padding: 50px;  
  color: #666;  
}  
  
.notes-grid {  
  display: grid;  
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));  
  gap: 20px;  
}  
  
.note-card {  
  background: white;  
  border: 1px solid #e4e7ed;  
  border-radius: 8px;  
  padding: 20px;  
  cursor: pointer;  
  transition: all 0.3s ease;  
}  
  
.note-card:hover {  
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);  
  transform: translateY(-2px);  
}  
  
.note-title {  
  margin: 0 0 10px 0;  
  color: #333;  
  font-size: 18px;  
  font-weight: 600;  
}  
  
.note-preview {  
  color: #666;  
  line-height: 1.5;  
  margin: 0 0 15px 0;  
  min-height: 40px;  
}  
  
.note-meta {  
  display: flex;  
  justify-content: space-between;  
  align-items: center;  
  border-top: 1px solid #f0f0f0;  
  padding-top: 10px;  
}  
  
.note-date {  
  color: #999;  
  font-size: 12px;  
}  
  
.note-actions {  
  display: flex;  
  gap: 8px;  
}  
  
.edit-btn, .delete-btn {  
  padding: 4px 8px;  
  border: none;  
  border-radius: 4px;  
  font-size: 12px;  
  cursor: pointer;  
}  
  
.edit-btn {  
  background-color: #e6f7ff;  
  color: #1890ff;  
}  
  
.edit-btn:hover {  
  background-color: #bae7ff;  
}  
  
.delete-btn {  
  background-color: #fff2f0;  
  color: #ff4d4f;  
}  
  
.delete-btn:hover {  
  background-color: #ffccc7;  
}  
</style>





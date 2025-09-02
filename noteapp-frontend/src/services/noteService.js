import { http } from './httpClient';  
import { config } from './config';  
  
class NoteService {  
  // 获取用户所有笔记  
  async getNotes() {  
    try {  
      const response = await http.get(config.notes.endpoints.list);  
      return {  
        success: true,  
        data: response.data || response  
      };  
    } catch (error) {  
      return {  
        success: false,  
        message: error.message || '获取笔记列表失败'  
      };  
    }  
  }  
  
  // 获取单个笔记详情  
  async getNoteById(id) {  
    try {  
      const response = await http.get(`${config.notes.endpoints.detail}/${id}`);  
      return {  
        success: true,  
        data: response.data || response  
      };  
    } catch (error) {  
      return {  
        success: false,  
        message: error.message || '获取笔记详情失败'  
      };  
    }  
  }  
  
  // 创建新笔记  
  async createNote(noteData) {  
    try {  
      const response = await http.post(config.notes.endpoints.create, noteData);  
      return {  
        success: true,  
        data: response.data || response,  
        message: '笔记创建成功'  
      };  
    } catch (error) {  
      return {  
        success: false,  
        message: error.message || '创建笔记失败'  
      };  
    }  
  }  
  
  // 更新笔记  
  async updateNote(noteData) {  
    try {  
      const response = await http.put(config.notes.endpoints.update, noteData);  
      return {  
        success: true,  
        data: response.data || response,  
        message: '笔记更新成功'  
      };  
    } catch (error) {  
      return {  
        success: false,  
        message: error.message || '更新笔记失败'  
      };  
    }  
  }  
  
  // 删除笔记  
  async deleteNote(id) {  
    try {  
      await http.delete(`${config.notes.endpoints.delete}/${id}`);  
      return {  
        success: true,  
        message: '笔记删除成功'  
      };  
    } catch (error) {  
      return {  
        success: false,  
        message: error.message || '删除笔记失败'  
      };  
    }  
  }  
}  
  
export const noteService = new NoteService();
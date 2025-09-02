package com.example.project.service;

import com.example.project.dto.form.NoteCreateForm;
import com.example.project.dto.form.NoteUpdateForm;
import com.example.project.dto.vo.NoteVO;

import java.util.List;

public interface NoteService {
    List<NoteVO> getUserNotes(Long userId);
    NoteVO getNoteById(Long id, Long userId);
    NoteVO createNote(NoteCreateForm form, Long userId);
    NoteVO updateNote(NoteUpdateForm form, Long userId);
    void deleteNote(Long id, Long userId);
}
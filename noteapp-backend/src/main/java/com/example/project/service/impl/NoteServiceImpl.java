package com.example.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.project.common.ex.BusinessException;
import com.example.project.dto.form.NoteCreateForm;
import com.example.project.dto.form.NoteUpdateForm;
import com.example.project.dto.vo.NoteVO;
import com.example.project.entity.Note;
import com.example.project.mapper.NoteMapper;
import com.example.project.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {
    private final NoteMapper noteMapper;

    @Override
    public List<NoteVO> getUserNotes(Long userId) {
        LambdaQueryWrapper<Note> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Note::getUserId, userId)
                .orderByDesc(Note::getUpdateTime);

        List<Note> notes = noteMapper.selectList(queryWrapper);
        return notes.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public NoteVO getNoteById(Long id, Long userId) {
        Note note = noteMapper.selectById(id);
        if (note == null || !note.getUserId().equals(userId)) {
            throw new BusinessException("笔记不存在或无权限访问");
        }
        return convertToVO(note);
    }

    @Override
    public NoteVO createNote(NoteCreateForm form, Long userId) {
        Note note = new Note();
        note.setTitle(form.getTitle());
        note.setContent(form.getContent());
        note.setUserId(userId);
        note.setCreateTime(LocalDateTime.now());
        note.setUpdateTime(LocalDateTime.now());

        int result = noteMapper.insert(note);
        if (result <= 0) {
            throw new BusinessException("创建笔记失败");
        }

        return convertToVO(note);
    }

    @Override
    public NoteVO updateNote(NoteUpdateForm form, Long userId) {
        Note existingNote = noteMapper.selectById(form.getId());
        if (existingNote == null || !existingNote.getUserId().equals(userId)) {
            throw new BusinessException("笔记不存在或无权限修改");
        }

        existingNote.setTitle(form.getTitle());
        existingNote.setContent(form.getContent());
        existingNote.setUpdateTime(LocalDateTime.now());

        int result = noteMapper.updateById(existingNote);
        if (result <= 0) {
            throw new BusinessException("更新笔记失败");
        }

        return convertToVO(existingNote);
    }

    @Override
    public void deleteNote(Long id, Long userId) {
        Note note = noteMapper.selectById(id);
        if (note == null || !note.getUserId().equals(userId)) {
            throw new BusinessException("笔记不存在或无权限删除");
        }

        int result = noteMapper.deleteById(id);
        if (result <= 0) {
            throw new BusinessException("删除笔记失败");
        }
    }

    private NoteVO convertToVO(Note note) {
        NoteVO vo = new NoteVO();
        vo.setId(note.getId());
        vo.setTitle(note.getTitle());
        vo.setContent(note.getContent());
        vo.setUserId(note.getUserId());
        vo.setCreateTime(note.getCreateTime());
        vo.setUpdateTime(note.getUpdateTime());
        return vo;
    }
}
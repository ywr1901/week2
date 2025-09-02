package com.example.project.controller;

import com.example.project.common.Result;
import com.example.project.dto.form.NoteCreateForm;
import com.example.project.dto.form.NoteUpdateForm;
import com.example.project.dto.vo.NoteVO;
import com.example.project.service.NoteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {
    private final NoteService noteService;

    @GetMapping
    public Result<List<NoteVO>> getUserNotes(HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        return Result.ok(noteService.getUserNotes(userId));
    }

    @GetMapping("/{id}")
    public Result<NoteVO> getNoteById(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        return Result.ok(noteService.getNoteById(id, userId));
    }

    @PostMapping
    public Result<NoteVO> createNote(@Valid @RequestBody NoteCreateForm form, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        return Result.ok(noteService.createNote(form, userId));
    }

    @PutMapping
    public Result<NoteVO> updateNote(@Valid @RequestBody NoteUpdateForm form, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        return Result.ok(noteService.updateNote(form, userId));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteNote(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        noteService.deleteNote(id, userId);
        return Result.ok();
    }

    private Long getCurrentUserId(HttpServletRequest request) {
        // 从JWT token或session中获取当前用户ID
        // 这里需要根据您的认证机制实现
        String token = request.getHeader("Authorization");
        // 解析token获取userId
        return 1L; // 临时返回，需要实际实现
    }
}
package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/schedules") //공통 url 작업
public class ScheduleController {

    private final ScheduleService scheduleService;

    // 생성
    @PostMapping
    public ScheduleResponse create(@RequestBody ScheduleCreateRequest request) {
        return scheduleService.create(request);
    }

    // 전체 조회
    @GetMapping
    public List<ScheduleResponse> findAll() {
        return scheduleService.findAll();
    }

    // 단건 조회
    @GetMapping("/{id}")
    public ScheduleResponse findById(@PathVariable Long id) {
        return scheduleService.findById(id);
    }

    // 수정
    @PutMapping("/{id}")
    public ScheduleResponse update(
            @PathVariable Long id,
            @RequestBody ScheduleUpdateRequest request
    ) {
        return scheduleService.update(id, request);
    }

    // 삭제
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        scheduleService.delete(id);
        return "삭제 완료";
    }
    //댓글 생성
    @PostMapping("/{scheduleId}/comments")
    public CommentResponse createComment(
            @PathVariable Long scheduleId,
            @RequestBody CommentCreateRequest request
    ) {
        return scheduleService.createComment(scheduleId, request);
    }
}

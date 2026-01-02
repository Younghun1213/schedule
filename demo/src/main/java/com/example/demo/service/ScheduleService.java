package com.example.demo.service;


import com.example.demo.dto.*;
import com.example.demo.entity.Comment;
import com.example.demo.entity.Schedule;
import com.example.demo.repository.CommentRepository;
import com.example.demo.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor//자동 생성자 주입 (fina)
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final CommentRepository commentRepository;
    // 일정 생성
    public ScheduleResponse create(ScheduleCreateRequest request) {

        Schedule schedule = Schedule.builder()
                .title(request.getTitle())// 일정 제목
                .content(request.getContent())//일정 내용
                .author(request.getAuthor())//작성자
                .build();

        scheduleRepository.save(schedule);

        return convertToResponse(schedule);
    }

    // 전체 조회
    public List<ScheduleResponse> findAll() {
        return scheduleRepository.findAll().stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 단건 조회
    public ScheduleResponse findById(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("존재하지 않는 일정입니다."));
        return convertToResponse(schedule);
    }

    // 수정
    public ScheduleResponse update(Long id, ScheduleUpdateRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("존재하지 않는 일정입니다."));

        schedule.setTitle(request.getTitle());
        schedule.setContent(request.getContent());
        schedule.setAuthor(request.getAuthor());

        scheduleRepository.save(schedule);

                                                return convertToResponse(schedule);
    }

    // 삭제
    public void delete(Long id) {
        scheduleRepository.deleteById(id);
    }

    // 댓글 생성
    public CommentResponse createComment(Long scheduleId, CommentCreateRequest request) {

        Schedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("존재하지 않는 일정입니다."));

        //  댓글 10개 제한
        if (commentRepository.countByScheduleId(scheduleId) >= 10) {
            throw new RuntimeException("댓글은 최대 10개까지 작성할 수 있습니다.");
        }

        Comment comment = Comment.builder()
                .content(request.getContent())
                .author(request.getAuthor())
                .password(request.getPassword())
                .schedule(schedule)
                .build();

        Comment saved = commentRepository.save(comment);

        return CommentResponse.builder()
                .id(saved.getId())
                .content(saved.getContent())
                .author(saved.getAuthor())
                .createdAt(saved.getCreatedAt())
                .updatedAt(saved.getUpdatedAt())
                .build();
    }
    // Entity → Response DTO 변환

    private ScheduleResponse convertToResponse(Schedule schedule) {
        return ScheduleResponse.builder()
                .id(schedule.getId())
                .title(schedule.getTitle())
                .content(schedule.getContent())
                .author(schedule.getAuthor())
                .build();
    }

}


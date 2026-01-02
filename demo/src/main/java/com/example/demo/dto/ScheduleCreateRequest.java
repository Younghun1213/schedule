package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ScheduleCreateRequest {
    private String title;
    private String content;
    private String author;
    private LocalDateTime createdAt;
}

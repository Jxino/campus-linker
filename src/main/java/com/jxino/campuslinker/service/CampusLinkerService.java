package com.jxino.campuslinker.service;

import com.jxino.campuslinker.domain.ProjectSummary;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CampusLinkerService {
    public ProjectSummary getSummary() {
        return new ProjectSummary(
                "Campus Linker",
                "Spring Boot 기반 교내 팀 프로젝트 매칭 및 일정 관리 플랫폼",
                List.of("spring-boot", "java", "jpa", "mysql", "redis", "websocket"),
                List.of(
                "Team matching by interest and role",
                "Schedule coordination with milestone tracking",
                "Realtime project notification API"
                )
        );
    }
}

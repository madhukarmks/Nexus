package com.nexushr.app.controller;

import com.nexushr.common.web.ApiResponse;
import com.nexushr.domain.dto.NotificationDtos;
import com.nexushr.domain.model.NotificationMessage;
import com.nexushr.domain.service.NotificationApplicationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationApplicationService notificationApplicationService;

    public NotificationController(NotificationApplicationService notificationApplicationService) {
        this.notificationApplicationService = notificationApplicationService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ApiResponse<List<Map<String, Object>>> list(@RequestParam Long employeeId) {
        List<Map<String, Object>> items = notificationApplicationService.list(employeeId).stream()
                .map(notification -> Map.<String, Object>of(
                        "id", notification.getId(),
                        "subject", notification.getSubject(),
                        "body", notification.getBody(),
                        "channel", notification.getChannel(),
                        "status", notification.getStatus()
                ))
                .toList();
        return ApiResponse.success(items, "Notifications fetched");
    }

    @PostMapping("/announcements")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> announcement(@Valid @RequestBody NotificationDtos.NotificationRequest request) {
        return sent(notificationApplicationService.send(request), "Announcement sent");
    }

    @PostMapping("/reminders")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> reminder(@Valid @RequestBody NotificationDtos.NotificationRequest request) {
        return sent(notificationApplicationService.send(request), "Reminder sent");
    }

    @PostMapping("/email")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> email(@Valid @RequestBody NotificationDtos.NotificationRequest request) {
        return sent(notificationApplicationService.send(request), "Email queued");
    }

    @PostMapping("/sms")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ApiResponse<Map<String, Object>> sms(@Valid @RequestBody NotificationDtos.NotificationRequest request) {
        return sent(notificationApplicationService.send(request), "SMS queued");
    }

    private ApiResponse<Map<String, Object>> sent(NotificationMessage notification, String message) {
        return ApiResponse.success(Map.of(
                "id", notification.getId(),
                "subject", notification.getSubject(),
                "channel", notification.getChannel(),
                "status", notification.getStatus()
        ), message);
    }
}

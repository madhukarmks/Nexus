package com.nexushr.domain.service;

import com.nexushr.common.exception.ResourceNotFoundException;
import com.nexushr.domain.dto.NotificationDtos;
import com.nexushr.domain.model.Employee;
import com.nexushr.domain.model.NotificationMessage;
import com.nexushr.domain.model.NotificationStatus;
import com.nexushr.domain.repository.EmployeeRepository;
import com.nexushr.domain.repository.NotificationMessageRepository;
import java.util.List;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationApplicationService {

    private final NotificationMessageRepository notificationMessageRepository;
    private final EmployeeRepository employeeRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public NotificationApplicationService(NotificationMessageRepository notificationMessageRepository,
                                          EmployeeRepository employeeRepository,
                                          SimpMessagingTemplate messagingTemplate) {
        this.notificationMessageRepository = notificationMessageRepository;
        this.employeeRepository = employeeRepository;
        this.messagingTemplate = messagingTemplate;
    }

    public List<NotificationMessage> list(Long employeeId) {
        return notificationMessageRepository.findByEmployeeIdOrderByCreatedAtDesc(employeeId);
    }

    @Transactional
    public NotificationMessage send(NotificationDtos.NotificationRequest request) {
        NotificationMessage notification = new NotificationMessage();
        if (request.employeeId() != null) {
            Employee employee = employeeRepository.findById(request.employeeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
            notification.setEmployee(employee);
        }
        notification.setSubject(request.subject());
        notification.setBody(request.body());
        notification.setChannel(request.channel());
        notification.setStatus(NotificationStatus.SENT);
        NotificationMessage saved = notificationMessageRepository.save(notification);
        messagingTemplate.convertAndSend("/topic/notifications", saved.getSubject() + ": " + saved.getBody());
        return saved;
    }
}


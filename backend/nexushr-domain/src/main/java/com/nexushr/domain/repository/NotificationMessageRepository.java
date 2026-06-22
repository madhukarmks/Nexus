package com.nexushr.domain.repository;

import com.nexushr.domain.model.NotificationMessage;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationMessageRepository extends JpaRepository<NotificationMessage, Long> {
    List<NotificationMessage> findByEmployeeIdOrderByCreatedAtDesc(Long employeeId);
}


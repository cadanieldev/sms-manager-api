package com.daniel.sms_manager_api.infrastructure.repository;

import com.daniel.sms_manager_api.infrastructure.entity.SmsHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SmsHistoryRepository extends JpaRepository<SmsHistory, Long> {
    List<SmsHistory> findBySmsMessage_Id(Long id);
}

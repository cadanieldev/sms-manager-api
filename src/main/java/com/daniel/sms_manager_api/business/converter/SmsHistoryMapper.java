package com.daniel.sms_manager_api.business.converter;

import com.daniel.sms_manager_api.business.dto.SmsHistoryResponseDTO;
import com.daniel.sms_manager_api.infrastructure.entity.SmsHistory;
import org.springframework.stereotype.Component;


@Component
public class SmsHistoryMapper {

    public SmsHistoryResponseDTO toDto(SmsHistory smsHistory) {
        return SmsHistoryResponseDTO.builder()
                .statusMensagem(smsHistory.getStatusMensagem())
                .descricao(smsHistory.getDescricao())
                .id(smsHistory.getId())
                .smsMessageId(smsHistory.getSmsMessage().getId())
                .build();
    }



}

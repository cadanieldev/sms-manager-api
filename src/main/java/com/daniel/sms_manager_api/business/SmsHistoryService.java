package com.daniel.sms_manager_api.business;


import com.daniel.sms_manager_api.business.converter.SmsHistoryMapper;
import com.daniel.sms_manager_api.business.dto.SmsHistoryRequestDTO;
import com.daniel.sms_manager_api.business.dto.SmsHistoryResponseDTO;
import com.daniel.sms_manager_api.infrastructure.entity.SmsHistory;
import com.daniel.sms_manager_api.infrastructure.entity.SmsMessage;
import com.daniel.sms_manager_api.infrastructure.exceptions.ResourceNotFoundException;
import com.daniel.sms_manager_api.infrastructure.repository.SmsHistoryRepository;
import com.daniel.sms_manager_api.infrastructure.repository.SmsMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SmsHistoryService {

    private final SmsHistoryRepository smsHistoryRepository;
    private final SmsMessageRepository smsMessageRepository;
    private final SmsHistoryMapper mapper;

    public SmsHistoryResponseDTO salvarHistorico(SmsHistoryRequestDTO dto){
        SmsMessage sms = smsMessageRepository.findById(dto.getSmsMessageId()).orElseThrow(() ->
                new ResourceNotFoundException("Mensagem não encontrada."));

        //Criar a entidade/historico
        SmsHistory history = new SmsHistory();

        //Preenche o historico com dados
        history.setStatusMensagem(dto.getStatusMensagem());
        history.setDescricao(dto.getDescricao());

        //Relacionando-se com a entidade SmsMessage
        history.setSmsMessage(sms);

        SmsHistory historicoSalvo = smsHistoryRepository.save(history);

        //Salvar no repository
        return mapper.toDto(historicoSalvo);
    }


    public SmsHistoryResponseDTO consultarHistorico(Long id){
       SmsHistory history = smsHistoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException ("Histórico não encontrado."));
        return mapper.toDto(history);
    }

    public List<SmsHistoryResponseDTO> listarHistorico(){
        List<SmsHistory> histories = smsHistoryRepository.findAll();
        return histories.stream()
                .map(mapper::toDto)
                .toList();
    }

    public List<SmsHistoryResponseDTO> listarHistoricoPorMensagem(Long id){
        List<SmsHistory> histories = smsHistoryRepository.findBySmsMessage_Id(id);
        return histories.stream()
                .map(mapper::toDto)
                .toList();
    }

}

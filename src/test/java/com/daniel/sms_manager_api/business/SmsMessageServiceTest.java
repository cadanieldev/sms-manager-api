package com.daniel.sms_manager_api.business;

import com.daniel.sms_manager_api.business.dto.SmsMessageRequestDTO;
import com.daniel.sms_manager_api.infrastructure.entity.SmsMessage;
import com.daniel.sms_manager_api.infrastructure.enums.SmsStatus;
import com.daniel.sms_manager_api.infrastructure.repository.SmsMessageRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SmsMessageServiceTest {


    @Mock
    private SmsMessageRepository repository;

    @InjectMocks
    private SmsMessageService service;

    @Test
    void deveSalvarMensagemComSucesso(){
        //Criação dos dados
        SmsMessageRequestDTO dto = SmsMessageRequestDTO.builder()
                .remetente("Daniel")
                .numeroDestinatario("11949389439")
                .mensagem("Olá, teste unitário.")
                .build();

        //Quando houver a chamada para persistir no repository, ele devolve o primeiro argumento do metodo
        when(repository.save(any(SmsMessage.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Executar o service e guardar o retorno
        SmsMessage resultado = service.salvarMensagem(dto);

        //Verificações
        assertEquals("Daniel", resultado.getRemetente());
        assertEquals("11949389439", resultado.getNumeroDestinatario());
        assertEquals("Olá, teste unitário.", resultado.getMensagem());
        assertEquals(SmsStatus.PENDENTE, resultado.getStatus());
        assertNotNull(resultado.getDataCriada());
        assertFalse(resultado.getDataCriada().isAfter(LocalDateTime.now()));

        verify(repository, times(1)).save(any(SmsMessage.class));


    }
}

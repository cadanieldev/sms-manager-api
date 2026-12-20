package com.daniel.sms_manager_api.business;

import com.daniel.sms_manager_api.business.dto.SmsMessageRequestDTO;
import com.daniel.sms_manager_api.infrastructure.entity.SmsMessage;
import com.daniel.sms_manager_api.infrastructure.enums.SmsStatus;
import com.daniel.sms_manager_api.infrastructure.exceptions.ResourceNotFoundException;
import com.daniel.sms_manager_api.infrastructure.repository.SmsMessageRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.invocation.Invocation;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SmsMessageServiceTest {


    @Mock
    private SmsMessageRepository repository;

    @InjectMocks
    private SmsMessageService service;

    @Test
    void deveSalvarMensagemComSucesso() {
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

    @Test
    void deveLancarExcecaoQuandoMensagemNaoExistir(){

        Long id = 999L;

        //Simular uma consulta por ID vazio
        when(repository.findById(id)).thenReturn(Optional.empty());

        //Executar e verificar se a exceção foi lançada

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> service.consultarMensagem(id));

        // Verificando
        assertEquals("Mensagem não encontrada.", exception.getMessage());

        verify(repository, times(1)).findById(id);
        verifyNoMoreInteractions(repository);
    }

    @Test
    void deveConsultarUmaMensagemExistente(){

        //Criação da entidade com ID
        SmsMessage mensagem = SmsMessage.builder()
                .id(999L)
                .build();
        //Comportamento do repository
        when(repository.findById(999L)).thenReturn(Optional.of(mensagem));

        //Executar a service e verificar o resultado/guardar
        SmsMessage resultado = service.consultarMensagem(999L);

        //Verificações
        assertNotNull(resultado);
        assertEquals(999L, resultado.getId());

        verify(repository, times(1)).findById(999L);
    }

    @Test
    void deveAlterarStatusComSucesso(){

        //Criaçao da entidade com status inicial PENDENTE
        SmsMessage mensagem = SmsMessage.builder()
                .id(999L)
                .status(SmsStatus.PENDENTE)
                .build();

        //Comportamento do repository com duas operações repository

        when(repository.findById(999L)).thenReturn(Optional.of(mensagem));
        when(repository.save(any(SmsMessage.class))).thenAnswer(invocation -> invocation.getArgument(0));


        //Executar a service e guardar o resultado numa variavel
        SmsMessage resultado = service.alterarStatus(SmsStatus.ENVIADO, 999L);

        //Verificações
        assertNotNull(resultado);
        assertEquals(SmsStatus.ENVIADO, resultado.getStatus());

        verify(repository, times(1)).findById(999L);
        verify(repository, times(1)).save(any(SmsMessage.class));
    }


}

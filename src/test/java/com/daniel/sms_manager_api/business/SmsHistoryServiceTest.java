package com.daniel.sms_manager_api.business;


import com.daniel.sms_manager_api.business.converter.SmsHistoryMapper;
import com.daniel.sms_manager_api.business.dto.SmsHistoryRequestDTO;
import com.daniel.sms_manager_api.business.dto.SmsHistoryResponseDTO;
import com.daniel.sms_manager_api.infrastructure.entity.SmsHistory;
import com.daniel.sms_manager_api.infrastructure.entity.SmsMessage;
import com.daniel.sms_manager_api.infrastructure.exceptions.ResourceNotFoundException;
import com.daniel.sms_manager_api.infrastructure.repository.SmsHistoryRepository;
import com.daniel.sms_manager_api.infrastructure.repository.SmsMessageRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SmsHistoryServiceTest {

    @Mock
    SmsMessageRepository smsMessageRepository;

    @Mock
    SmsHistoryRepository smsHistoryRepository;

    @Mock
    SmsHistoryMapper mapper;

    @InjectMocks
    SmsHistoryService service;

    @Test
    void deveSalvarHistoricoComSucesso(){

        //Dados em entidade e dto
        SmsMessage mensagem = SmsMessage.builder()
                .id(999L)
                .remetente("Daniel")
                .build();

        SmsHistoryRequestDTO dto = SmsHistoryRequestDTO.builder()
                .statusMensagem("ENVIADO")
                .descricao("Mensagem enviada com sucesso")
                .smsMessageId(999L)
                .build();

        SmsHistoryResponseDTO rdto = SmsHistoryResponseDTO.builder()
                .id(999L)
                .statusMensagem("ENVIADO")
                .descricao("Mensagem enviada com sucesso")
                .smsMessageId(999L)
                .build();

        //Comportamento do mockito
        when(smsMessageRepository.findById(999L)).thenReturn(Optional.of(mensagem));
        when(smsHistoryRepository.save(any(SmsHistory.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(mapper.toDto(any(SmsHistory.class))).thenReturn(rdto);


        //Execução da service
        SmsHistoryResponseDTO resultado = service.salvarHistorico(dto);

        //Verificações
        assertNotNull(resultado);
        assertEquals("ENVIADO", resultado.getStatusMensagem());
        assertEquals(999L, resultado.getId());
        assertEquals("Mensagem enviada com sucesso", resultado.getDescricao());
        assertEquals(999L, resultado.getSmsMessageId());

       verify(smsMessageRepository, times(1)).findById(999L);
       verify(smsHistoryRepository, times(1)).save(any(SmsHistory.class));
       verify(mapper, times(1)).toDto(any(SmsHistory.class));
    }

    @Test
    void deveConsultarHistoricoComSucesso(){

        //Dados da entidade e dto
        SmsHistory mensagem = SmsHistory.builder()
                .id(999L)
                .statusMensagem("ENVIADO")
                .descricao("Mensagem enviada com sucesso")
                .build();
        SmsHistoryResponseDTO rdto = SmsHistoryResponseDTO.builder()
                .id(999L)
                .statusMensagem("ENVIADO")
                .descricao("Mensagem enviada com sucesso")
                .smsMessageId(999L)
                .build();

        //Configurar o mockito
        when(smsHistoryRepository.findById(999L)).thenReturn(Optional.of(mensagem));
        when(mapper.toDto(any(SmsHistory.class))).thenReturn(rdto);

        //Execução da service
        SmsHistoryResponseDTO resultado = service.consultarHistorico(999L);

        //Verificações
        assertNotNull(resultado);
        assertEquals("Mensagem enviada com sucesso", resultado.getDescricao());
        assertEquals("ENVIADO", resultado.getStatusMensagem());
        assertEquals(999L, resultado.getId());
        assertEquals(999L, resultado.getSmsMessageId());

        verify(smsHistoryRepository, times(1)).findById(999L);
        verify(mapper, times(1)).toDto(any(SmsHistory.class));
    }

    @Test
    void deveLancarExcecaoQuandoHistoricoNaoExistir(){

        Long id = 999L;

        //Comportamento do mockito
        when(smsHistoryRepository.findById(id)).thenReturn(Optional.empty());

        //Execução da exceçao
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> service.consultarHistorico(id));

        //Verificações
        assertEquals("Histórico não encontrado.", exception.getMessage());

        verify(smsHistoryRepository, times(1)).findById(id);
        verify(mapper, never()).toDto(any(SmsHistory.class));
    }

    @Test
    void deveListarHistoricosComSucesso(){

        //Criação da entidade
        SmsHistory enviado = SmsHistory.builder()
                .id(1L)
                .statusMensagem("ENVIADO")
                .build();

        SmsHistory entregue = SmsHistory.builder()
                .id(2L)
                .statusMensagem("ENTREGUE")
                .build();

        //DTO

        SmsHistoryResponseDTO rdtoEnviado = SmsHistoryResponseDTO.builder()
                .id(1L)
                .statusMensagem("ENVIADO")
                .descricao("Mensagem enviada com sucesso.")
                .smsMessageId(1L)
                .build();

        SmsHistoryResponseDTO rdtoEntregue = SmsHistoryResponseDTO.builder()
                .id(2L)
                .statusMensagem("ENTREGUE")
                .descricao("Mensagem entregue com sucesso")
                .smsMessageId(2L)
                .build();

        //Agrupar as entidades em lista

        List<SmsHistory> historicos = List.of(enviado, entregue);

        //Comportamento findAll no mockito
        when(smsHistoryRepository.findAll()).thenReturn(historicos);
        when(mapper.toDto(enviado)).thenReturn(rdtoEnviado);
        when(mapper.toDto(entregue)).thenReturn(rdtoEntregue);

        //Execução da service

        List<SmsHistoryResponseDTO> resultado = service.listarHistorico();

        //Verificações
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("ENVIADO", resultado.get(0).getStatusMensagem());
        assertEquals("ENTREGUE", resultado.get(1).getStatusMensagem());

        verify(smsHistoryRepository, times(1)).findAll();
        verify(mapper, times(1)).toDto(enviado);
        verify(mapper,times(1)).toDto(entregue);
    }

    @Test
    void deveRetornarListaVaziaQuandoNaoExistiremHistoricos(){

        //Comportamento do mockito
        when(smsHistoryRepository.findAll()).thenReturn(List.of());

        //Service
        List<SmsHistoryResponseDTO> resultado = service.listarHistorico();

        //Verificações
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());

        verify(smsHistoryRepository, times(1)).findAll();

    }

    @Test
    void deveListarHistoricoPorMensagem(){

        //Entidade

        SmsHistory enviado = SmsHistory.builder()
                .id(10L)
                .statusMensagem("ENVIADO")
                .build();

        SmsHistory entregue = SmsHistory.builder()
                .id(20L)
                .statusMensagem("ENTREGUE")
                .build();

        //DTO
        SmsHistoryResponseDTO rdtoEnviado = SmsHistoryResponseDTO.builder()
                .id(10L)
                .statusMensagem("ENVIADO")
                .descricao("Mensagem enviada com sucesso.")
                .smsMessageId(5L)
                .build();

        SmsHistoryResponseDTO rdtoEntregue = SmsHistoryResponseDTO.builder()
                .id(20L)
                .statusMensagem("ENTREGUE")
                .descricao("Mensagem entregue com sucesso")
                .smsMessageId(5L)
                .build();

        List<SmsHistory> historicos = List.of(enviado, entregue);

        Long id = 5L;

        when(smsHistoryRepository.findBySmsMessage_Id(id)).thenReturn(historicos);
        when(mapper.toDto(enviado)).thenReturn(rdtoEnviado);
        when(mapper.toDto(entregue)).thenReturn(rdtoEntregue);

        //Execução da service

        List<SmsHistoryResponseDTO> resultado = service.listarHistoricoPorMensagem(id);

        //Verificações
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("ENVIADO", resultado.get(0).getStatusMensagem());
        assertEquals("ENTREGUE", resultado.get(1).getStatusMensagem());

        verify(smsHistoryRepository, times(1)).findBySmsMessage_Id(id);
        verify(mapper, times(1)).toDto(enviado);
        verify(mapper,times(1)).toDto(entregue);

    }

    @Test
    void deveRetornarUmaListaVaziaQuandoNaoPossuirHistorico(){

        Long id = 5L;

        //Comportamento do mockito
        when(smsHistoryRepository.findBySmsMessage_Id(id)).thenReturn(List.of());

        //Service

        List<SmsHistoryResponseDTO> resultado = service.listarHistoricoPorMensagem(id);

        //Verificações
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());

        verify(smsHistoryRepository, times(1)).findBySmsMessage_Id(id);

    }


}

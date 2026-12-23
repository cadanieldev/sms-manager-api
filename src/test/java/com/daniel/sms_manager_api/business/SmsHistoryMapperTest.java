package com.daniel.sms_manager_api.business;

import com.daniel.sms_manager_api.business.converter.SmsHistoryMapper;
import com.daniel.sms_manager_api.business.dto.SmsHistoryResponseDTO;
import com.daniel.sms_manager_api.infrastructure.entity.SmsHistory;
import com.daniel.sms_manager_api.infrastructure.entity.SmsMessage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SmsHistoryMapperTest {

    private final SmsHistoryMapper mapper = new SmsHistoryMapper();

    @Test
    void deveConverterEntidadeParaDtoComSucesso(){

        SmsMessage mensagem = SmsMessage.builder()
                .id(5L)
                .build();

        SmsHistory historico = SmsHistory.builder()
                .id(10L)
                .statusMensagem("ENVIADO")
                .descricao("Mensagem enviada com sucesso.")
                .smsMessage(mensagem)
                .build();

        SmsHistoryResponseDTO resultado = mapper.toDto(historico);

        //Verificações
        assertEquals(10L, resultado.getId());
        assertEquals("ENVIADO", resultado.getStatusMensagem());
        assertEquals("Mensagem enviada com sucesso.", resultado.getDescricao());
        assertEquals(5L, resultado.getSmsMessageId());

    }

    @Test
    void deveLancarExcecaoQuandoEntidadeForNula(){

        NullPointerException exception = assertThrows(NullPointerException.class, () -> mapper.toDto(null));

        assertNotNull(exception);
    }


}

package com.daniel.sms_manager_api.business.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SmsHistoryRequestDTO {

    @NotBlank(message = "O status da mensagem é obrigatório.")
    private String statusMensagem;
    @NotBlank(message = "A descrição é obrigatória.")
    private String descricao;
    @NotNull(message = "O ID da mensagem é obrigatório.")
    @Positive(message = "O ID da mensagem deve ser maior que zero.")
    private Long smsMessageId;

}

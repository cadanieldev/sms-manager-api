package com.daniel.sms_manager_api.business.dto;

import com.daniel.sms_manager_api.infrastructure.enums.SmsStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SmsMessageRequestDTO {

    @NotBlank(message = "O remetente é obrigatório.")
    private String remetente;
    @NotBlank(message = "O número do destinatário é obrigatório.")
    private String numeroDestinatario;
    @NotBlank(message = "Mensagem obrigatória.")
    @Size(min = 3, max = 50, message = "A mensagem deve conter entre 3 a 50 caracteres.")
    private String mensagem;
    private SmsStatus statusEnvio;

}

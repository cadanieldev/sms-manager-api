package com.daniel.sms_manager_api.controller;

import com.daniel.sms_manager_api.business.SmsHistoryService;
import com.daniel.sms_manager_api.business.dto.SmsHistoryRequestDTO;
import com.daniel.sms_manager_api.business.dto.SmsHistoryResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historico")
@RequiredArgsConstructor
public class SmsHistoryController {

    private final SmsHistoryService service;

    @PostMapping
    public ResponseEntity<SmsHistoryResponseDTO> salvar(@RequestBody @Valid SmsHistoryRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvarHistorico(dto));
    }

    @GetMapping
    public ResponseEntity<List<SmsHistoryResponseDTO>> listar(){
        return ResponseEntity.ok(service.listarHistorico());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SmsHistoryResponseDTO> consultar(@PathVariable Long id){
        return ResponseEntity.ok(service.consultarHistorico(id));
    }

    @GetMapping("/mensagem/{id}")
    public ResponseEntity<List<SmsHistoryResponseDTO>> listaPorMensagem(@PathVariable Long id){
        return ResponseEntity.ok(service.listarHistoricoPorMensagem(id));
    }
}

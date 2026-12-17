package com.topaz.transacciones.controller;

import com.topaz.transacciones.service.TransaccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("transaccion")
@RequiredArgsConstructor
public class TransaccionController {

    private final TransaccionService transaccionService;

    @PatchMapping("/reversar/{id}")
    public ResponseEntity<Void> reversar(@PathVariable Long id){
        transaccionService.reversar(id);

        return ResponseEntity.noContent().build();
    }

}

package com.topaz.transacciones.service;

import com.topaz.transacciones.entity.EstadoTransaccion;
import com.topaz.transacciones.entity.Transaccion;
import com.topaz.transacciones.exception.EstadoInvalidoException;
import com.topaz.transacciones.exception.NoEncontradaException;
import com.topaz.transacciones.exception.PlazoReversionException;
import com.topaz.transacciones.repository.TransaccionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;
    private  static final long PLAZO_HORAS = 24;

    @Transactional
    public void reversar(Long id) {
        Transaccion transaccion = transaccionRepository
                .findById(id)
                .orElseThrow(() ->
                        new NoEncontradaException("Transaccion no encontrada con id:: "+ id));
        validarEstado(transaccion);
        validarPlazoReversion(transaccion);
    }

    private void validarEstado(Transaccion transaccion) {
        if (!transaccion.getEstado().equals(EstadoTransaccion.APROBADA)) {
            throw new EstadoInvalidoException("Solo se pueden reversar transaccciones aprobadas");
        }
    }

    private void validarPlazoReversion(Transaccion transaccion){
        LocalDateTime limite = transaccion.getFechaCreacion().plusHours(PLAZO_HORAS);

        if (LocalDateTime.now().isAfter(limite)){
            throw new PlazoReversionException("La transaccion supero el limite permitido para la reversion");
        }
    }
}

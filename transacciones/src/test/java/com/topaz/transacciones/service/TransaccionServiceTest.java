package com.topaz.transacciones.service;

import com.topaz.transacciones.entity.EstadoTransaccion;
import com.topaz.transacciones.entity.Transaccion;
import com.topaz.transacciones.exception.PlazoReversionException;
import com.topaz.transacciones.repository.TransaccionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransaccionServiceTest {

    @Mock
    private TransaccionRepository transaccionRepository;
    @InjectMocks
    private TransaccionService transaccionService;

    @Test
    void deberiaRechazarReversionDespuesDe24Horas() {

        Transaccion transaccion = Transaccion.builder()
                .id(1L)
                .monto(new BigDecimal("100000"))
                .estado(EstadoTransaccion.APROBADA)
                .fechaCreacion(LocalDateTime.now().minusHours(25))
                .version(0L)
                .build();

        when(transaccionRepository.findById(1L)).thenReturn(Optional.of(transaccion));

        assertThrows(PlazoReversionException.class, () -> transaccionService.reversar(1L));
        assertEquals(EstadoTransaccion.APROBADA, transaccion.getEstado());

        verify(transaccionRepository, never()).saveAndFlush(any(Transaccion.class));
    }
}

package com.topaz.transacciones.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal monto;
    @Enumerated(EnumType.STRING)
    private EstadoTransaccion estado;
    private LocalDateTime fechaCreacion;
    @Version
    private Long version;
}


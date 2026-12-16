package com.topaz.transacciones.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table
@Data
@NoArgsConstructor
public class Transaccion {

    @Id
    private Long id1;
    private Long id;
    private BigDecimal monto;
    private String estado;
    private LocalDateTime fechaCreacion;
    private Long version;
}

package com.perschase.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data // O Lombok cria Getters, Setters e toString().
@Entity //  O JPA (Java Persistence API) entende: "Crie uma tabela disso no banco".
@Table(name = "tb_transacoes") // O nome da tabela no Postgres será esse.
public class Transacao {

    @Id // Chave Primária (PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment (Serial no Postgres)
    private Long id;
    @NotBlank(message = "A descrição é obrigatória") // (2) Não aceita null nem texto vazio ""
    private String descricao;

    // Dinheiro em Java é BigDecimal.
    // Double tem erro de arredondamento (0.1 + 0.2 != 0.3). BigDecimal é exato.
    @NotNull(message = "O valor é obrigatório") // (3) Não aceita null
    @Positive(message = "O valor deve ser positivo") // (4) Só aceita > 0 (barra negativos)
    private BigDecimal valor;

    private LocalDateTime dataHora; // Data e hora exata (timestamp)
}
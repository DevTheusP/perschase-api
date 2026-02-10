package com.perschase.api.repository;

import com.perschase.api.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Diz pro Spring: "Isso aqui gerencia o banco de dados"
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    // Cadê o código?
    // O JpaRepository já traz pronto: save(), findAll(), findById(), delete()...
    // Você não precisa escrever SQL nenhum para o básico.
}
/*
Herança (extends JpaRepository): Ao dizer <Transacao, Long>, ensinamos ao repositório que ele vai guardar objetos do tipo Transacao e que a chave primária (id) é um número Long.

O Spring gera o código SQL em tempo de execução (Runtime).

No Java, uma interface é um "contrato". Ela diz o que tem que ser feito, mas não como. Quando você roda o projeto, o Spring (usando um conceito chamado Proxy Dinâmico) cria uma classe em memória que implementa essa interface para você.

    Você escreve: repository.save(transacao)

    O Spring traduz em tempo real para: INSERT INTO tb_transacoes...
 */
package com.perschase.api.service;

import com.perschase.api.model.Transacao;
import com.perschase.api.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service // Diz pro Spring: "Aqui estão as regras de negócio"
public class TransacaoService {

    @Autowired
    private TransacaoRepository repository; // O Service fala com o Repository

    public List<Transacao> listarTodas() {
        // Poderia ter uma regra aqui: "Só mostre transações do usuário X"
        return repository.findAll();
    }

    public Transacao salvar(Transacao transacao) {
        // REGRA DE NEGÓCIO:
        // "Se o usuário não mandou a data, o sistema define a data de agora"
        if (transacao.getDataHora() == null) {
            transacao.setDataHora(LocalDateTime.now());
        }

        // Outra regra imaginária: "Se valor > 10.000, notificar COAF"

        return repository.save(transacao);
    }
    // Adicione no TransacaoService
    public void deletar(Long id) {
        // Verifica se existe antes (opcional, mas boa prática)
        if (repository.existsById(id)) {
            repository.deleteById(id);
        }
        // Se não existir, a gente ignora ou lança erro (por enquanto ignora pra simplificar)
    }
}
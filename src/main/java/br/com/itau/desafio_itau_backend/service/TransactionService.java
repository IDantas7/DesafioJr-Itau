package br.com.itau.desafio_itau_backend.service;

import br.com.itau.desafio_itau_backend.model.Transaction;
import br.com.itau.desafio_itau_backend.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class TransactionService {

    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();
    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction criar(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public Transaction buscarPorId(long id) {
        Optional<Transaction> buscandoTransacao = transactionRepository.findById(id);
        if (buscandoTransacao.isPresent()) {
            return buscandoTransacao.get();
        }else {
            throw new RuntimeException("Transacao nao encontrada");
        }
    }

    public List<Transaction> buscarTodos() {
        return transactionRepository.findAll();
    }

    public Transaction atualizar(Transaction transaction){
        Optional<Transaction> atualizarTransacao = transactionRepository.findById(transaction.getId());
        if (atualizarTransacao.isPresent()) {
            return transactionRepository.save(transaction);
        }else  {
            throw new RuntimeException("Transacao nao encontrada");
        }
    }

    public void deletar(long id){
        Optional<Transaction> deletarTransacao = transactionRepository.findById(id);
        if (deletarTransacao.isPresent()) {
            transactionRepository.deleteById(id);
        }else  {
            throw new RuntimeException("Transacao nao encontrada");
        }

    }

    public DoubleSummaryStatistics getStatistics() {
        OffsetDateTime now = OffsetDateTime.now();
        return transactions.stream()
                .filter(t -> t.getDataHora().isAfter(now.minusSeconds(60)))
                .mapToDouble(Transaction::getValor)
                .summaryStatistics();
    }

}

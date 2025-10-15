package br.com.itau.desafio_itau_backend.controller;

import br.com.itau.desafio_itau_backend.model.Transaction;
import br.com.itau.desafio_itau_backend.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class TrasactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/transaction")
    @ResponseStatus(HttpStatus.OK)
    public List<Transaction> listarTodos() {
        return transactionService.buscarTodos();
    }

    @GetMapping("/transaction/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Transaction buscarPorId(@PathVariable Long id) {
        return transactionService.buscarPorId(id);
    }

    @PostMapping("/transaction")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction salvar(@RequestBody Transaction transaction) {
        return transactionService.criar(transaction);
    }

    @DeleteMapping("/transaction/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        transactionService.deletar(id);
    }

    @PutMapping("/transaction/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Transaction atualizar(@PathVariable Long id, @RequestBody Transaction transaction) {
        return transactionService.atualizar(transaction);
    }
}


package br.com.itau.desafio_itau_backend.model;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "T_Transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
            generator = "SEQ_TRANSACTION")
    @SequenceGenerator(
            name = "SEQ_TRANSACTION",
            sequenceName = "SEQ_TRANSACTION",
            allocationSize = 1
    )
    private Long id;

    private double valor;

    @Column(name = "DATAHORA")
    private OffsetDateTime dataHora;

    public Transaction(double valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public Transaction() {
    }

    public Long getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }
}

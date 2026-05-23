package org.example.model;

import java.time.LocalDate;

public class Precipitacao {
    private final Double valor;
    private final LocalDate data;


    public Precipitacao(Double valor, LocalDate data) {
        this.valor = valor;
        this.data = data;
    }

    public Double getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }
}

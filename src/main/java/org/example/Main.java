package org.example;

import org.example.service.Filter;
import org.example.service.ReadCsv;

import java.time.LocalDate;
import java.time.Month;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ReadCsv readCsv = new ReadCsv();

        Map<LocalDate, Double> precipitacoes = readCsv.csvToObject("dados.csv");
        Filter filter = new Filter();
        filter.totalPrecipitacaoPorMes(precipitacoes, 2025);
        filter.diaMaiorMenorPrecipitacao(precipitacoes, 2025);
        filter.mesMaiorMenorPrecipitacao(precipitacoes, 2025);
        filter.mediaPrecipitacaoAno(precipitacoes, 2025);
        filter.mediaPrecipitacaoPorMes(precipitacoes, 2025, Month.MARCH);
        filter.top10DiasMaiorPrecipitacao(precipitacoes, 2025);
    }
}
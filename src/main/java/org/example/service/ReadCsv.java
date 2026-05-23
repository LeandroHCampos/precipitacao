package org.example.service;

import org.example.model.Precipitacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;


public class ReadCsv {
    public Map<LocalDate, Double> csvToObject(String csvFile) {
        String line;
        Map<LocalDate, Double> precipitacoes = new HashMap<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(csvFile))){
            // Nessa condicional, o reader lê o valor do cabeçalho mas atribui a variavel '_', que é uma variavel ignorada pois não vamos utiliza-la.
            if ((line = reader.readLine()) != null){
                var _ =  line;
            }
            while ((line = reader.readLine()) != null){
                String[] dados = line.split(";");
                Precipitacao precipitacao = new Precipitacao(
                        Double.parseDouble(dados[1]),
                        LocalDate.parse(dados[2])
                );
                precipitacoes.put(precipitacao.getData(), precipitacao.getValor());
            }
            } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return precipitacoes;
    }

    public void imprimirPrecipitacoes(Map<LocalDate, Double> precipitacoes){
        precipitacoes.forEach((data, precipitacao) -> {
            System.out.println(data +" "+ precipitacao);
        });
    }
}

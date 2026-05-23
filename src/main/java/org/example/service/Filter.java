package org.example.service;

import java.time.LocalDate;
import java.time.Month;
import java.util.Map;
import java.util.TreeMap;

public class Filter {

    // Total de precipitação para cada mês do ano
    public Map<Month, Double> totalPrecipitacaoPorMes(Map<LocalDate, Double> precipitacoes, int ano) {
        Map<Month, Double> resultado = new TreeMap<>();

        for (LocalDate data : precipitacoes.keySet()) {
            if (data.getYear() == ano) {
                Month mes = data.getMonth();
                double valorAtual = 0.0;

                if (resultado.containsKey(mes)) {
                    valorAtual = resultado.get(mes);
                }

                resultado.put(mes, valorAtual + precipitacoes.get(data));
            }
        }

        return resultado;
    }

    // Dia de maior e menor precipitação no ano
    public void diaMaiorMenorPrecipitacao(Map<LocalDate, Double> precipitacoes, int ano) {
        TreeMap<Double, LocalDate> resultado = new TreeMap<>();

        for (LocalDate data : precipitacoes.keySet()) {
            if (data.getYear() == ano) {
                resultado.put(precipitacoes.get(data), data);
            }
        }

        Map.Entry<Double, LocalDate> menor = resultado.firstEntry();
        Map.Entry<Double, LocalDate> maior = resultado.lastEntry();

        System.out.println("Dia de menor precipitação: " + menor.getValue() + " -> " + menor.getKey());
        System.out.println("Dia de maior precipitação: " + maior.getValue() + " -> " + maior.getKey());
    }

    // Mês de maior e menor precipitação no ano
    public void mesMaiorMenorPrecipitacao(Map<LocalDate, Double> precipitacoes, int ano) {
        Map<Month, Double> totalPorMes = totalPrecipitacaoPorMes(precipitacoes, ano);
        TreeMap<Double, Month> resultado = new TreeMap<>();

        for (Month mes : totalPorMes.keySet()) {
            resultado.put(totalPorMes.get(mes), mes);
        }

        Map.Entry<Double, Month> menor = resultado.firstEntry();
        Map.Entry<Double, Month> maior = resultado.lastEntry();

        System.out.println("Mês de menor precipitação: " + menor.getValue() + " -> " + menor.getKey());
        System.out.println("Mês de maior precipitação: " + maior.getValue() + " -> " + maior.getKey());
    }

    // Média de precipitação do ano
    public void mediaPrecipitacaoAno(Map<LocalDate, Double> precipitacoes, int ano) {
        double soma = 0.0;
        int count = 0;

        for (LocalDate data : precipitacoes.keySet()) {
            if (data.getYear() == ano) {
                soma = soma + precipitacoes.get(data);
                count = count + 1;
            }
        }

        double media = soma / count;
        System.out.println("Média de precipitação do ano " + ano + ": " + media);
    }

    // Média de precipitação de um mês do ano
    public void mediaPrecipitacaoPorMes(Map<LocalDate, Double> precipitacoes, int ano, Month mes) {
        double soma = 0.0;
        int count = 0;

        for (LocalDate data : precipitacoes.keySet()) {
            if (data.getYear() == ano && data.getMonth() == mes) {
                soma = soma + precipitacoes.get(data);
                count = count + 1;
            }
        }

        double media = soma / count;
        System.out.println("Média de precipitação de " + mes + "/" + ano + ": " + media);
    }

    // Os 10 dias de maior precipitação no ano
    public void top10DiasMaiorPrecipitacao(Map<LocalDate, Double> precipitacoes, int ano) {
        TreeMap<Double, LocalDate> resultado = new TreeMap<>();

        for (LocalDate data : precipitacoes.keySet()) {
            if (data.getYear() == ano) {
                resultado.put(precipitacoes.get(data), data);
            }
        }

        System.out.println("Top 10 dias de maior precipitação:");
        int count = 0;
        for (Double valor : resultado.descendingKeySet()) {
            if (count == 10) break;
            System.out.println(resultado.get(valor) + " -> " + valor);
            count = count + 1;
        }
    }
}
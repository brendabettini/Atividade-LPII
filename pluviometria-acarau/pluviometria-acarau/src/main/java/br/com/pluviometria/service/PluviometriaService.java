package br.com.pluviometria.service;

import br.com.pluviometria.model.RegistroChuva;
import br.com.pluviometria.repository.PluviometriaRepository;

import java.util.*;

public class PluviometriaService {

    private final PluviometriaRepository repository;

    public PluviometriaService(PluviometriaRepository repository) {
        this.repository = repository;
    }

    public TreeMap<Integer, Double> totalPorMes(int ano) {
        TreeMap<Integer, Double> totais = new TreeMap<>();

        for (int mes = 1; mes <= 12; mes++) {
            totais.put(mes, 0.0);
        }

        for (RegistroChuva r : repository.getPorAno(ano)) {
            totais.merge(r.getMes(), r.getValor(), Double::sum);
        }

        return totais;
    }

    public RegistroChuva diaMaiorPrecipitacao(int ano) {
        List<RegistroChuva> lista = repository.getPorAno(ano);
        if (lista.isEmpty()) return null;
        return Collections.max(lista);   // usa Comparable (por valor)
    }

    public RegistroChuva diaMenorPrecipitacao(int ano) {
        List<RegistroChuva> lista = repository.getPorAno(ano);
        if (lista.isEmpty()) return null;
        return Collections.min(lista);
    }

    public int mesMaiorPrecipitacao(int ano) {
        TreeMap<Integer, Double> totais = totalPorMes(ano);
        return totais.entrySet()
                     .stream()
                     .max(Map.Entry.comparingByValue())
                     .map(Map.Entry::getKey)
                     .orElse(-1);
    }

    public int mesMenorPrecipitacao(int ano) {
        TreeMap<Integer, Double> totais = totalPorMes(ano);
        return totais.entrySet()
                     .stream()
                     .min(Map.Entry.comparingByValue())
                     .map(Map.Entry::getKey)
                     .orElse(-1);
    }

    public double mediaPrecipitacaoAno(int ano) {
        List<RegistroChuva> lista = repository.getPorAno(ano);
        if (lista.isEmpty()) return 0.0;

        double soma = 0.0;
        for (RegistroChuva r : lista) soma += r.getValor();
        return soma / lista.size();
    }

    public TreeMap<Integer, Double> mediaPorMes(int ano) {
        TreeMap<Integer, Double> medias = new TreeMap<>();

        for (int mes = 1; mes <= 12; mes++) {
            List<RegistroChuva> registrosMes = repository.getPorAnoMes(ano, mes);
            if (registrosMes.isEmpty()) {
                medias.put(mes, 0.0);
                continue;
            }
            double soma = 0.0;
            for (RegistroChuva r : registrosMes) soma += r.getValor();
            medias.put(mes, soma / registrosMes.size());
        }

        return medias;
    }

    public List<RegistroChuva> topNDiasMaiorPrecipitacao(int ano, int n) {
        List<RegistroChuva> lista = repository.getPorAno(ano);

        PriorityQueue<RegistroChuva> minHeap =
                new PriorityQueue<>(n, Comparator.comparingDouble(RegistroChuva::getValor));

        for (RegistroChuva r : lista) {
            minHeap.offer(r);
            if (minHeap.size() > n) {
                minHeap.poll();
            }
        }

        List<RegistroChuva> topN = new ArrayList<>(minHeap);
        topN.sort(Comparator.comparingDouble(RegistroChuva::getValor).reversed());
        return topN;
    }

    public List<RegistroChuva> top10DiasMaiorPrecipitacao(int ano) {
        return topNDiasMaiorPrecipitacao(ano, 10);
    }
}

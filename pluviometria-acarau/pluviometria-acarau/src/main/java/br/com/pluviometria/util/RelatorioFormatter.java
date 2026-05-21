package br.com.pluviometria.util;

import br.com.pluviometria.model.RegistroChuva;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class RelatorioFormatter {

    private static final String LINHA =
            "───────────────────────────────────────────────────────────────";

    private RelatorioFormatter();

    public static void imprimirCabecalho(int ano) {
        System.out.println(LINHA);
        System.out.printf("  ATIVIDADE LPII  ");
        System.out.println(LINHA);
        System.out.println();
    }

    public static void imprimirTotalPorMes(TreeMap<Integer, Double> totais) {
        System.out.println("TOTAL POR MÊS");
        System.out.println(LINHA);
        System.out.printf("%-15s  %10s%n", "Mês", "Total ");
        System.out.println(LINHA);

        for (Map.Entry<Integer, Double> entry : totais.entrySet()) {
            String nomeMes = nomeMes(entry.getKey());
            System.out.printf("%-15s  %10.1f mm%n", nomeMes, entry.getValue());
        }
        System.out.println();
    }

    public static void imprimirDiaExtremo(RegistroChuva maior, RegistroChuva menor) {
        System.out.println("DIA COM MAIOR E MENOR REGISTRO");
        System.out.println(LINHA);
        if (maior != null) {
            System.out.printf("Maior: %s  :  %.1f mm%n",
                    maior.getData(), maior.getValor());
        }
        if (menor != null) {
            System.out.printf("Menor: %s  :  %.1f mm%n",
                    menor.getData(), menor.getValor());
        }
        System.out.println();
    }

    public static void imprimirMesExtremo(int mesMaior, double totalMaior,
                                          int mesMenor, double totalMenor) {
        System.out.println("MÊS COM MAIOR E MENOR REGISTRO  ");
        System.out.println(LINHA);
        System.out.printf("Maior: %s  :  %.1f mm%n", nomeMes(mesMaior), totalMaior);
        System.out.printf("Menor: %s  :  %.1f mm%n", nomeMes(mesMenor), totalMenor);
        System.out.println();
    }

    public static void imprimirMediaAnual(double media, int ano) {
        System.out.println("MÉDIA DIÁRIA POR ANO");
        System.out.println(LINHA);
        System.out.printf("Média de %d: %.2f mm/dia%n", ano, media);
        System.out.println();
    }

    public static void imprimirMediaPorMes(TreeMap<Integer, Double> medias) {
        System.out.println("MÉDIA DIÁRIA MÊS ");
        System.out.println(LINHA);
        System.out.printf("%-15s  %12s%n", "Mês", "Média );
        System.out.println(LINHA);

        for (Map.Entry<Integer, Double> entry : medias.entrySet()) {
            System.out.printf("%-15s  %12.2f mm/dia%n",
                    nomeMes(entry.getKey()), entry.getValue());
        }
        System.out.println();
    }

    public static void imprimirTopNDias(List<RegistroChuva> topN, int n) {
        System.out.printf("DIAS DE MAIOR REGISTRO %n", n);
        System.out.println(LINHA);
        System.out.printf("%-5s  %-12s  %-15s  %10s%n",
                "Rank", "Data", "Mês", "Precipitação");
        System.out.println(LINHA);

        int rank = 1;
        for (RegistroChuva r : topN) {
            System.out.printf("%-5d  %-12s  %-15s  %10.1f mm%n",
                    rank++, r.getData(), nomeMes(r.getMes()), r.getValor());
        }
        System.out.println();
    }

    public static String nomeMes(int mes) {
        return Month.of(mes).getDisplayName(TextStyle.FULL, PT_BR);
    }
}

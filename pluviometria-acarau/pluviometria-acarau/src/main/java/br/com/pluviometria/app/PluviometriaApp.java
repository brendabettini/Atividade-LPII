package br.com.pluviometria.app;

import br.com.pluviometria.model.RegistroChuva;
import br.com.pluviometria.repository.PluviometriaRepository;
import br.com.pluviometria.service.PluviometriaService;
import br.com.pluviometria.util.RelatorioFormatter;

import java.io.IOException;
import java.util.List;
import java.util.TreeMap;
public class PluviometriaApp {

    public static void main(String[] args) {

        final int ANO        = 2025;
        final int TOP_N_DIAS = 10;

        PluviometriaRepository repository = new PluviometriaRepository();

        try {
            repository.carregar();
        } catch (IOException e) {
            System.err.println("Erro ao carregar o arquivo CSV: " + e.getMessage());
            System.exit(1);
        }

        PluviometriaService service = new PluviometriaService(repository);

        RelatorioFormatter.imprimirCabecalho(ANO);

        TreeMap<Integer, Double> totaisMes = service.totalPorMes(ANO);
        RelatorioFormatter.imprimirTotalPorMes(totaisMes);
        RegistroChuva diaMaior = service.diaMaiorPrecipitacao(ANO);
        RegistroChuva diaMenor = service.diaMenorPrecipitacao(ANO);
        RelatorioFormatter.imprimirDiaExtremo(diaMaior, diaMenor);

        int mesMaior = service.mesMaiorPrecipitacao(ANO);
        int mesMenor = service.mesMenorPrecipitacao(ANO);
        RelatorioFormatter.imprimirMesExtremo(
                mesMaior, totaisMes.get(mesMaior),
                mesMenor, totaisMes.get(mesMenor));

        double mediaAnual = service.mediaPrecipitacaoAno(ANO);
        RelatorioFormatter.imprimirMediaAnual(mediaAnual, ANO);

        TreeMap<Integer, Double> mediasMes = service.mediaPorMes(ANO);
        RelatorioFormatter.imprimirMediaPorMes(mediasMes);

        List<RegistroChuva> top10 = service.topNDiasMaiorPrecipitacao(ANO, TOP_N_DIAS);
        RelatorioFormatter.imprimirTopNDias(top10, TOP_N_DIAS);

        RelatorioFormatter.imprimirRodape();
    }
}

package br.com.pluviometria.repository;

import br.com.pluviometria.model.RegistroChuva;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PluviometriaRepository {

    private static final String ARQUIVO_CSV = "/pluviometria_acarau_2025.csv";
    private static final String SEPARADOR   = ";";

    private final List<RegistroChuva> registros = new ArrayList<>();

    public void carregar() throws IOException {
        registros.clear();

        try (InputStream is = getClass().getResourceAsStream(ARQUIVO_CSV)) {
            if (is == null) {
                throw new IOException("Arquivo CSV não encontrado: " + ARQUIVO_CSV);
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {
                String linha;
                boolean primeiraLinha = true;

                while ((linha = reader.readLine()) != null) {
                    if (primeiraLinha) {
                        primeiraLinha = false;
                        continue;
                    }

                    linha = linha.trim();
                    if (linha.isEmpty()) continue;

                    RegistroChuva registro = parseLinha(linha);
                    if (registro != null) {
                        registros.add(registro);
                    }
                }
            }
        }
    }

    private RegistroChuva parseLinha(String linha) {
        try {
            String[] partes = linha.split(SEPARADOR);
            if (partes.length < 4) return null;

            long       id    = Long.parseLong(partes[0].trim());
            double     valor = Double.parseDouble(partes[1].trim());
            LocalDate  data  = LocalDate.parse(partes[2].trim());
            int        posto = Integer.parseInt(partes[3].trim());

            return new RegistroChuva(id, valor, data, posto);

        } catch (Exception e) {
            System.err.println("Linha ignorada por erro de parse: " + linha);
            return null;
        }
    }

    public List<RegistroChuva> getTodos() {
        return Collections.unmodifiableList(registros);
    }

    public List<RegistroChuva> getPorAno(int ano) {
        List<RegistroChuva> resultado = new ArrayList<>();
        for (RegistroChuva r : registros) {
            if (r.getAno() == ano) resultado.add(r);
        }
        return resultado;
    }

    public List<RegistroChuva> getPorAnoMes(int ano, int mes) {
        List<RegistroChuva> resultado = new ArrayList<>();
        for (RegistroChuva r : registros) {
            if (r.getAno() == ano && r.getMes() == mes) resultado.add(r);
        }
        return resultado;
    }
}

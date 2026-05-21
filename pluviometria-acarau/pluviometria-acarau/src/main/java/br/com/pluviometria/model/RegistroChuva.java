package br.com.pluviometria.model;

import java.time.LocalDate;
import java.util.Objects;

public class RegistroChuva implements Comparable<RegistroChuva> {

    private final long id;
    private final double valor;
    private final LocalDate data;
    private final int posto;

    public RegistroChuva(long id, double valor, LocalDate data, int posto) {
        this.id    = id;
        this.valor = valor;
        this.data  = data;
        this.posto = posto;
    }

    public long getId()        { return id; }
    public double getValor()   { return valor; }
    public LocalDate getData() { return data; }
    public int getPosto()      { return posto; }

    public int getMes()  { return data.getMonthValue(); }

    public int getAno()  { return data.getYear(); }

    public int getDia()  { return data.getDayOfMonth(); }

    @Override
    public int compareTo(RegistroChuva outro) {
        return Double.compare(this.valor, outro.valor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RegistroChuva)) return false;
        RegistroChuva r = (RegistroChuva) o;
        return id == r.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return String.format("RegistroChuva{id=%d, data=%s, valor=%.1f mm, posto=%d}",
                id, data, valor, posto);
    }
}

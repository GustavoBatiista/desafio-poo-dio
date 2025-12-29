package br.dio.desafio.dominio;

import java.time.LocalDate;

public class Mentoria extends Conteudo {

    private LocalDate data;

    @Override
    public double calcularXp() {
        double xpBase = XP_PADRAO + 20d;
        return aplicarBonus(xpBase);
    }

    public Mentoria(Modalidade modalidade) {
        super(modalidade);
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String toString() {
        return "Mentoria [titulo=" + getTitulo() + ", descricao=" + getDescricao() + ", Data=" + this.data + "]";
    }

}

package br.dio.desafio.dominio;

public class Curso extends Conteudo {

    private int cargaHoraria;

    @Override
    public double calcularXp() {
        double XP_BASE = (XP_PADRAO * cargaHoraria);
        return aplicarBonus(XP_BASE);
    }

    public Curso(Modalidade modalidade) {
        super(modalidade);
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return "Curso [titulo=" + getTitulo() + ", descricao=" + getDescricao() + ", cargaHoraria=" + cargaHoraria
                + "]";
    }

}

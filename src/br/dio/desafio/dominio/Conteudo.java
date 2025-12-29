package br.dio.desafio.dominio;

public abstract class Conteudo {

    protected static final Double XP_PADRAO = 10d;

    private String titulo;
    private String descricao;
    private Modalidade modalidade;

    protected double aplicarBonus(double XP_BASE) {
        return modalidade.aplicarBonus(XP_BASE);
    }

    public abstract double calcularXp();

    public static Double getXpPadrao() {
        return XP_PADRAO;
    }

    public Conteudo(Modalidade modalidade) {
        this.modalidade = modalidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Modalidade getModalidade() {
        return modalidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

}

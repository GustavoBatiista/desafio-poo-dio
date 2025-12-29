package br.dio.desafio.dominio;

public enum Modalidade {

    PRESENCIAL(1.5),
    ONLINE(1.2);

    private final double multiplicadorXp;

    Modalidade(double multiplicadorXp) {
        this.multiplicadorXp = multiplicadorXp;
    }

    public double aplicarBonus(double XP_BASE) {
        return XP_BASE * multiplicadorXp;
    }
}

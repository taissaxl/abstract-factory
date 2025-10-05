package org.example;

public class AtendimentoPetShop {

    private final Banho banho;
    private final Tosa tosa;

    public AtendimentoPetShop(FabricaAbstrata fabrica) {
        this.banho = fabrica.createBanho();
        this.tosa = fabrica.createTosa();
    }

    public String realizarBanho() {
        return banho.executar();
    }

    public String realizarTosa() {
        return tosa.executar();
    }
}

package org.example;

public class FabricaGato implements FabricaAbstrata {

    @Override
    public Banho createBanho() {
        return new BanhoGato();
    }

    @Override
    public Tosa createTosa() {
        return new TosaGato();
    }
}

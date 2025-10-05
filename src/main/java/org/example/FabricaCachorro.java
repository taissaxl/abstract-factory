package org.example;

public class FabricaCachorro implements FabricaAbstrata {

    @Override
    public Banho createBanho() {
        return new BanhoCachorro();
    }

    @Override
    public Tosa createTosa() {
        return new TosaCachorro();
    }
}

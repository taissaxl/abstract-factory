package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AtendimentoPetshopTest {

    @Test
    void deveExecutarBanhoParaCachorro() {
        FabricaAbstrata fabrica = new FabricaCachorro();
        AtendimentoPetShop atendimento = new AtendimentoPetShop(fabrica);
        assertEquals("Banho para Cachorro (shampoo neutro, escovação e secagem)", atendimento.realizarBanho());
    }

    @Test
    void deveExecutarTosaParaCachorro() {
        FabricaAbstrata fabrica = new FabricaCachorro();
        AtendimentoPetShop atendimento = new AtendimentoPetShop(fabrica);
        assertEquals("Tosa para Cachorro (padrão higiênica com acabamento na tesoura)", atendimento.realizarTosa());
    }

    @Test
    void deveExecutarBanhoParaGato() {
        FabricaAbstrata fabrica = new FabricaGato();
        AtendimentoPetShop atendimento = new AtendimentoPetShop(fabrica);
        assertEquals("Banho para Gato (banheira antiestresse e secagem silenciosa)", atendimento.realizarBanho());
    }

    @Test
    void deveExecutarTosaParaGato() {
        FabricaAbstrata fabrica = new FabricaGato();
        AtendimentoPetShop atendimento = new AtendimentoPetShop(fabrica);
        assertEquals("Tosa para Gato (padrão leão, com cuidado extra nas áreas sensíveis)", atendimento.realizarTosa());
    }
}


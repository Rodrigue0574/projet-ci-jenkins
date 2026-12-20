package ci.kyr;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatriceTest {

    @Test
    void doitAdditionnerDeuxNombres() {
        Calculatrice calculatrice = new Calculatrice();

        int resultat = calculatrice.additionner(5, 3);

        assertEquals(8, resultat);
    }
}
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class KalkulatorTest {
    @Test
    public void testPenjumlahan() {
        Kalkulator calc = new Kalkulator();
        calc.setNumber1(1);
        calc.setNumber2(1);
        Assertions.assertEquals(2, calc.penjumlahan());
    }

    @Test
    public void testPengurangan() {
        Kalkulator calc = new Kalkulator();
        calc.setNumber1(5);
        calc.setNumber2(3);
        Assertions.assertEquals(2, calc.pengurangan());
    }

    @Test
    public void testPerkalian() {
        Kalkulator calc = new Kalkulator();
        calc.setNumber1(4);
        calc.setNumber2(3);
        Assertions.assertEquals(12, calc.perkalian());
    }

    @Test
    public void testPembagian() {
        Kalkulator calc = new Kalkulator();
        calc.setNumber1(10);
        calc.setNumber2(2);
        Assertions.assertEquals(5, calc.pembagian());
    }

    @Test
    public void testNull() {
        Kalkulator calc = new Kalkulator();
        Assertions.assertNotNull(calc.getNumber1());
    }
}

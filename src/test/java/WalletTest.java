import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WalletTest {
    @Test
    public void testOwner(){
        Wallet wallet = new Wallet();
        wallet.setOwner("Suki");
        Assertions.assertEquals("Suki", wallet.getOwner());
    }

    @Test
    public void testAddCard(){
        Wallet wallet = new Wallet();
        wallet.addCard("KTP");
        wallet.addCard("SIM");
        wallet.addCard("ATM");
        Assertions.assertEquals(3, wallet.getCards().size());
        Assertions.assertTrue(wallet.getCards().contains("ATM"));
    }

    @Test
    public void testTakeCard(){
        Wallet wallet = new Wallet();
        wallet.addCard("STNK");
        wallet.takeCard("STNK");
        Assertions.assertFalse(wallet.getCards().contains("STNK"));
    }

    @Test
    public void testTambahMoney(){
        Wallet wallet = new Wallet();
        wallet.tambahMoney(50000);
        wallet.tambahMoney(20000);
        Assertions.assertEquals(70000, wallet.getMoney());
    }

    @Test
    public void testAmbilMoney(){
        Wallet wallet = new Wallet();
        wallet.tambahMoney(40000);
        wallet.ambilMoney(15000);
        Assertions.assertEquals(25000, wallet.getMoney());
    }

    @Test
    public void testTotalMoney(){
        Wallet wallet = new Wallet();
        wallet.tambahMoney(150000);
        wallet.ambilMoney(50000);
        wallet.tambahMoney(5000);
        Assertions.assertEquals(105000, wallet.getMoney());
    }
}
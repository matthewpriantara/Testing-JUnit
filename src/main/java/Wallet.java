import java.util.ArrayList;
import java.util.List;

public class Wallet {
    private String owner;
    private List<String> cards;
    private int money;

    public Wallet() {
        this.cards = new ArrayList<>();
        this.money = 0;
    }

    // Owner
    public void setOwner(String owner){
        this.owner = owner;
    }
    public String getOwner(){
        return owner;
    }

    // Cards
    public List<String> getCards(){
        return cards;
    }
    public void addCard(String card){
        cards.add(card);
    }
    public void takeCard(String card){
        cards.remove(card);
    }

    // Uangs
    public int getMoney(){
        return money;
    }
    public void tambahMoney(int amount){
        this.money += amount;
    }
    public void ambilMoney(int amount){
        if(amount <= this.money){
            this.money -= amount;
        }
    }
}
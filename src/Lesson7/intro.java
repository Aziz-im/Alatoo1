package Lesson7;

import java.util.ArrayList;

abstract class Payment {
    private String shop;

    public Payment(String shop) {
        this.shop = shop;
    }

    public abstract boolean pay(double sum);

    public String getShop() {
        return shop;
    }
}

class Card extends Payment {
    private String number;
    private String cvv;

    public Card(String shop, String number, String cvv) {
        super(shop);
        this.number = number;
        this.cvv = cvv;
    }

    @Override
    public boolean pay(double sum) {
        boolean ok = number.length() == 16;
        System.out.println("Card " + sum + " (" + getShop() + "): " + ok);
        return ok;
    }
}

class PayPal extends Payment {
    private String email;

    public PayPal(String shop, String email) {
        super(shop);
        this.email = email;
    }

    @Override
    public boolean pay(double sum) {
        boolean ok = email.contains("@") && email.contains(".");
        System.out.println("PayPal " + sum + " (" + getShop() + "): " + ok);
        return ok;
    }
}

class Crypto extends Payment {
    private String wallet;

    public Crypto(String shop, String wallet) {
        super(shop);
        this.wallet = wallet;
    }

    @Override
    public boolean pay(double sum) {
        boolean ok = wallet.startsWith("0x");
        System.out.println("Crypto " + sum + " (" + getShop() + "): " + ok);
        return ok;
    }
}

public class intro {
    public static void main(String[] args) {
        ArrayList<Payment> list = new ArrayList<>();
        list.add(new Card("M1", "1234567812345678", "123"));
        list.add(new Card("M2", "12345", "321"));
        list.add(new PayPal("M3", "aziz@gmail.com"));
        list.add(new PayPal("M4", "azizgmail"));
        list.add(new Crypto("M5", "0x9f3a7b21c4"));
        list.add(new Crypto("M6", "9f3a7b21c4"));

        for (Payment p : list) {
            p.pay(250.00);
        }
    }
}
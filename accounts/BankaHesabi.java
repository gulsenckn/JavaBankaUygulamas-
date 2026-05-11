package com.bank.app.accounts;

import java.util.Random;

// Vadesiz ve Yatırım hesaplarının türetileceği ana sınıf.
public class BankaHesabi {
    private String iban;
    protected double bakiye; // Alt sınıflardan erişebilmek için protected tanımlandı.

    public BankaHesabi(double bakiye) {
        this.bakiye = bakiye;
        // 16 haneli rastgele IBAN üretimi
        this.iban = "TR" + (1000000000000000L + (long)(new Random().nextDouble() * 8999999999999999L));
    }

    public double getBakiye() { return bakiye; }
    public void setBakiye(double bakiye) { this.bakiye = bakiye; }
    public String getIban() { return iban; }

    @Override
    public String toString() {
        return "IBAN: " + iban + " Bakiye: " + bakiye;
    }
}

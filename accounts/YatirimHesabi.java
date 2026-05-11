package com.bank.app.accounts;

// BankaHesabi sınıfından kalıtım alan yatırım hesabımız.
public class YatirimHesabi extends BankaHesabi {
    private String hesapTuru;

    public YatirimHesabi(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Yatırım";
    }

    public void paraEkle(double miktar) {
        this.bakiye += miktar;
        System.out.println("Yatırım hesabınıza " + miktar + " TL eklendi.");
    }

    public void paraCek(double miktar) {
        if (this.bakiye >= miktar) {
            this.bakiye -= miktar;
            System.out.println("Yatırım hesabınızdan " + miktar + " TL çekildi.");
        } else {
            System.out.println("Yetersiz bakiye.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Tür: " + hesapTuru;
    }
}
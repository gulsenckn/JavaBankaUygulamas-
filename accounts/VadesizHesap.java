package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

// BankaHesabi sınıfındaki özellikleri miras alıyoruz.
public class VadesizHesap extends BankaHesabi {
    private String hesapTuru;

    public VadesizHesap(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Vadesiz";
    }

    // İki hesap objesini parametre olarak alıp birinden düşüp diğerine ekleme yapıyoruz.
    public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
        // Gönderen hesabın bakiyesi eksiye düşmesin diye kontrol ediyoruz.
        if (gonderenHesap.getBakiye() >= miktar) {
            gonderenHesap.setBakiye(gonderenHesap.getBakiye() - miktar); // Giden para
            aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar);       // Gelen para
            System.out.println(miktar + " TL transfer başarıyla gerçekleşti.");
        } else {
            System.out.println("Yetersiz bakiye. Transfer başarısız.");
        }
    }

    // Vadesiz hesaptan kredi kartının borcunu ödeme metodu.
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        // Yine hesabımızda yeterli para var mı diye bakıyoruz.
        if (this.bakiye >= miktar) {
            this.bakiye -= miktar; // Hesaptan parayı çektik
            kart.setGuncelBorc(kart.getGuncelBorc() - miktar); // Kartın borcunu güncelledik
            System.out.println(miktar + " TL kredi kartı borcu ödendi.");
        } else {
            System.out.println("Hesapta yeterli bakiye yok.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Tür: " + hesapTuru;
    }
}
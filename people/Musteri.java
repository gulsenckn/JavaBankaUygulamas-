package com.bank.app.people;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import java.util.ArrayList;
import java.util.Random;

// Musteri sınıfı Kisi sınıfından miras alıyor (Inheritance).
public class Musteri extends Kisi {
    private String musteriNumarasi;
    // Müşterinin birden fazla hesabı ve kartı olabileceği için bunları ArrayList içinde tutuyoruz.
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi); // Ata sınıfın constructor'ını çağırıyoruz.
        this.musteriNumarasi = rastgeleNumaraUret(); // Dökümanda istendiği gibi otomatik numara ataması.
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    // Müşteri numarasını manuel girmemek için rastgele üreten yardımcı metodumuz.
    private String rastgeleNumaraUret() {
        Random rnd = new Random();
        return "MNO" + (10000 + rnd.nextInt(90000));
    }

    // Parametre olarak gelen string'e göre ilgili hesabı oluşturup listeye ekliyoruz.
    public void hesapEkle(String hesapTuru) {
        if (hesapTuru.equalsIgnoreCase("Vadesiz")) {
            hesaplar.add(new VadesizHesap(0.0));
            System.out.println("Vadesiz hesap oluşturuldu.");
        } else if (hesapTuru.equalsIgnoreCase("Yatırım")) {
            hesaplar.add(new YatirimHesabi(0.0));
            System.out.println("Yatırım hesabı oluşturuldu.");
        } else {
            System.out.println("Geçersiz hesap türü.");
        }
    }

    // Kredi kartı nesnesi oluşturup müşterinin kart listesine dahil ediyoruz.
    public void krediKartiEkle(double limit) {
        krediKartlari.add(new KrediKarti(limit, 0.0));
        System.out.println("Kredi kartı oluşturuldu.");
    }

    // Yönergeye göre silme işlemi. Bakiye 0 değilse silmiyor, if-else ile kontrolü sağlama alıyoruz.
    public void hesapSil(BankaHesabi hesap) {
        if (hesap.getBakiye() > 0) {
            System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
        } else if (hesap.getBakiye() == 0) {
            hesaplar.remove(hesap); // Bakiye sıfırsa hesabı ArrayList'ten çıkarıyoruz.
            System.out.println("Hesap silindi.");
        }
    }

    // Kartı silmeden önce borcu var mı diye kontrol ettiğimiz metot.
    public void krediKartiSil(KrediKarti kart) {
        if (kart.getGuncelBorc() == 0) {
            krediKartlari.remove(kart);
            System.out.println("Kredi kartı silindi.");
        } else {
            System.out.println("Lütfen öncelikle borç ödemesi yapınız.");
        }
    }
    
    // Test aşamasında listelere dışarıdan erişmek için getter metotları.
    public ArrayList<BankaHesabi> getHesaplar() { return hesaplar; }
    public ArrayList<KrediKarti> getKrediKartlari() { return krediKartlari; }

    @Override
    public String toString() {
        return super.toString() + ", Müşteri No: " + musteriNumarasi;
    }
}
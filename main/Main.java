package com.bank.app.main;

import com.bank.app.people.Musteri;
import com.bank.app.people.BankaPersoneli;
import com.bank.app.accounts.*;
import com.bank.app.cards.KrediKarti;

/**
 * Bu sınıf, banka sisteminin tüm fonksiyonlarını 
 * proje dökümanındaki senaryoya uygun olarak test eder[cite: 46].
 */
public class Main {
    public static void main(String[] args) {
        
        // 0. Banka Personeli Oluşturma
        // Personel bilgileri Elif Çeken olarak güncellendi.
        BankaPersoneli personel = new BankaPersoneli("Elif", "Çeken", "elif@gmail.com", 5553457);
        System.out.println("Personel: " + personel);

        // 1. Müşteri Oluşturma
        // Proje yönergesine göre müşteri nesnesi oluşturuluyor[cite: 47].
        Musteri m1 = new Musteri("Gülşen", "Çeken", "gulsencekenn@mail.com", 532);
        System.out.println("Müşteri: " + m1);
        
        // Müşteriyi personelin listesine ekleyerek ilişkilendiriyoruz[cite: 22].
        personel.getMusteriler().add(m1);
        System.out.println("Bilgi: Müşteri " + m1.getAd() + ", " + personel.getAd() + " isimli personelin listesine eklendi.\n");

        // 2. Müşteri Adına Hesap Açma
        // Parametre olarak hesap türü verilerek vadesiz ve yatırım hesapları açılıyor[cite: 25, 48].
        m1.hesapEkle("vadesiz"); // İndeks 0
        m1.hesapEkle("yatirim"); // İndeks 1

        VadesizHesap vHesap = (VadesizHesap) m1.getHesaplar().get(0);
        YatirimHesabi yHesap = (YatirimHesabi) m1.getHesaplar().get(1);

        // 3. Hesaba Para Yatırma [cite: 49]
        yHesap.paraEkle(1500); // Yatırım hesabına 1500 TL eklendi[cite: 33].
        vHesap.setBakiye(500); // Vadesiz hesaba 500 TL başlangıç bakiyesi verildi.

        // 4. Hesaplar Arasında Para Transferi [cite: 50]
        // Vadesiz hesaptan yatırım hesabına 200 TL aktarılıyor[cite: 29, 30].
        vHesap.paraTransferi(yHesap, vHesap, 200); 

        // 5. Müşteriye Kredi Kartı Tanımlama ve Borç Ödeme [cite: 51, 52]
        m1.krediKartiEkle(5000); // 5000 TL limitli kart oluşturuldu[cite: 26].
        KrediKarti kart = m1.getKrediKartlari().get(0);
        kart.setGuncelBorc(150); // Test için 150 TL borç tanımlandı.
        
        // Vadesiz hesaptan kredi kartı borcu ödeniyor[cite: 31, 32].
        vHesap.krediKartiBorcOdeme(kart, 150); 

        // 6. Gerekli Şartlar Sağlandığında Hesap Silme İşlemi [cite: 53]
        System.out.println("\n------ Silme Testi ------");
        // Bakiye 0'dan büyük olduğu için sistem uyarı vermelidir[cite: 27].
        m1.hesapSil(yHesap); 
        
        // Silme işleminin gerçekleşmesi için bakiyeyi sıfırlıyoruz.
        yHesap.paraCek(yHesap.getBakiye()); 
        
        // Bakiye 0 olduğu için hesap başarıyla silinecektir[cite: 28].
        m1.hesapSil(yHesap); 
        
        System.out.println("\n--- Tüm Senaryolar Başarıyla Tamamlandı ---");
    }
}
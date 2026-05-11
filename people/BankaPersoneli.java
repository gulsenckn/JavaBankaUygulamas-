package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;

// BankaPersoneli sınıfı Kisi sınıfından miras almaktadır[cite: 21].
public class BankaPersoneli extends Kisi {
    
    private String personelID;
    
    // Banka personelinin temsilcisi olduğu müşterileri saklamak için ArrayList oluşturuyoruz[cite: 22].
    private ArrayList<Musteri> musteriler;

    // Uygun constructor yapısı[cite: 37].
    public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {
        // Ata sınıf olan Kisi'nin constructor'ına bilgileri gönderiyoruz.
        super(ad, soyad, email, telefonNumarasi); 
        
        // PersonelID değerini random number generator kullanarak otomatik olarak türetiyoruz[cite: 36].
        this.personelID = "PER" + (1000 + new Random().nextInt(9000)); 
        this.musteriler = new ArrayList<>(); // Müşteriler listesini başlatıyoruz[cite: 22].
    }

    // Gerekli get ve set metotları[cite: 35].
    public String getPersonelID() { return personelID; }
    
    public ArrayList<Musteri> getMusteriler() { return musteriler; }
    
    public void setMusteriler(ArrayList<Musteri> musteriler) { this.musteriler = musteriler; }

    /**
     * Bu metot, personelin tüm kişisel bilgilerini ve 
     * sistemdeki ID'sini tek bir satırda yazdırır.
     */
    @Override
    public String toString() {
        // super.getAd() gibi metotlarla Kisi sınıfındaki private değişkenlere erişiyoruz.
        return "Banka Personeli [" +
               "Ad: " + getAd() + 
               ", Soyad: " + getSoyad() + 
               ", E-posta: " + getEmail() + 
               ", Telefon: " + getTelefonNumarasi() + 
               ", Personel ID: " + personelID + 
               "]";
    }
}
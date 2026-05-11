package com.bank.app.people;

// Hem müşteri hem de banka personeli için ortak özellikleri tuttuğumuz ata (super) sınıf.
public class Kisi {
    private String ad;
    private String soyad;
    private String email;
    private int telefonNumarasi;

    // Sınıftan nesne üretilirken ilk değerleri atamak için constructor kullanıyoruz.
    public Kisi(String ad, String soyad, String email, int telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.telefonNumarasi = telefonNumarasi;
    }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }
    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getTelefonNumarasi() { return telefonNumarasi; }
    public void setTelefonNumarasi(int telefonNumarasi) { this.telefonNumarasi = telefonNumarasi; }

    // Ekrana yazdırırken bellek adresi yerine anlamlı bir metin görmek için toString'i eziyoruz (Override).
    @Override
    public String toString() {
        return "Ad: " + ad + ", Soyad: " + soyad + ", Email: " + email;
    }
}
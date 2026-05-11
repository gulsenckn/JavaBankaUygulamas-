package com.bank.app.cards;

import java.util.Random;

public class KrediKarti {
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanilabilirLimit;

    public KrediKarti(double limit, double guncelBorc) {
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        // Kullanılabilir limiti manuel atamak yerine dinamik olarak hesaptan çıkartıyoruz.
        this.kullanilabilirLimit = limit - guncelBorc; 
        this.kartNumarasi = rastgeleKartNumarasi(); // Yönergeye uygun random kart no.
    }

    // Kart numarası gerçekçi dursun diye 4'lü bloklar halinde rastgele atama yaptım.
    private String rastgeleKartNumarasi() {
        return "4500 " + (1000 + new Random().nextInt(9000)) + " " + 
               (1000 + new Random().nextInt(9000)) + " " + (1000 + new Random().nextInt(9000));
    }

    public double getGuncelBorc() { return guncelBorc; }
    
    // Borç her değiştiğinde kullanılabilir limitin de arka planda güncellenmesi şart.
    public void setGuncelBorc(double guncelBorc) { 
        this.guncelBorc = guncelBorc; 
        this.kullanilabilirLimit = this.limit - this.guncelBorc; // Güncelleme işlemi
    }
    
    public double getLimit() { return limit; }
    public double getKullanilabilirLimit() { return kullanilabilirLimit; }

    @Override
    public String toString() {
        return "Kart No: " + kartNumarasi + ", Borç: " + guncelBorc + ", Kullanılabilir Limit: " + kullanilabilirLimit;
    }
}
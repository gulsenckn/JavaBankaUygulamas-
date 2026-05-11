package com.bank.app.service;

import com.bank.app.people.Musteri;

// İş mantığını ve ileride eklenebilecek veritabanı benzeri operasyonları yönetecek servis sınıfımız.
public class BankaService {
    public void musteriBilgileriniGoster(Musteri musteri) {
        System.out.println("--- Müşteri Özeti ---");
        System.out.println(musteri.toString());
    }
}
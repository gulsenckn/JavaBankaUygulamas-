package com.bank.app.accounts;

import java.util.UUID;

// 'abstract' yaptık çünkü tek başına bir "Hesap" olmaz; 
// ya vadesizdir ya yatırım. Bu sadece bir şablon!
public abstract class Hesap {

    // Alt sınıflar (Vadesiz, Yatirim) doğrudan kullansın diye protected
    protected String iban;
    protected double bakiye;

    public Hesap(double bakiye) {
        // Her yeni hesap açıldığında otomatik ve benzersiz 12 haneli bir IBAN çakıyoruz
        this.iban = UUID.randomUUID().toString().substring(0,12);
        this.bakiye = bakiye;
    }

    // Bakiyeyi okumak için standart getter
    public double getBakiye() { 
        return bakiye; 
    }

    // Bakiyeyi güncellemek (para yatırma/çekme sonrası) için setter
    public void setBakiye(double bakiye) { 
        this.bakiye = bakiye; 
    }
}
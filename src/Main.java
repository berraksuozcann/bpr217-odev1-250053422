public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Odev 1 | Berrak Su Ozcan | 250053422");

        // Odalar
        Oda oda1 = new Oda(101, "Çift", 2, 2500);
        Oda oda2 = new Oda(102, "Tek", 1, 1800);
        Oda oda3 = new Oda(201, "Aile", 4, 3200);

        // Misafirler
        Misafir misafir1 = new Misafir("Su", "Ozcan", "05321112233");
        Misafir misafir2 = new Misafir("Zeynep", "Erdim", "05424445566");

        // Rezervasyonlar
        // oda1 iki farkli rezervasyonda kullaniliyor
        Rezervasyon rez1 = new Rezervasyon(misafir1, oda1, 2, 5);
        Rezervasyon rez2 = new Rezervasyon(misafir2, oda1, 1, 8);
        Rezervasyon rez3 = new Rezervasyon(misafir1, oda2, 1, 3);

        // Fiyat guncellemeden once
        System.out.println("Fiyat guncellemeden once:");
        System.out.println("Rez1: " + rez1.toplamUcret());
        System.out.println("Rez2: " + rez2.toplamUcret());

        // Ayni odanin fiyatini %10 artir
        oda1.fiyatGuncelle(10);

        // Fiyat guncelledikten sonra
        System.out.println("Fiyat guncelledikten sonra:");
        System.out.println("Rez1: " + rez1.toplamUcret());
        System.out.println("Rez2: " + rez2.toplamUcret());

        // Rezervasyon ozetleri
        rez1.ozetYazdir();
        rez2.ozetYazdir();
        rez3.ozetYazdir();

        // Gecersiz denemeler (rapor icin tek tek yorumdan cikarip calistirin)
        // new Misafir("Su", "Zeynep", "123456789012");
        // new Rezervasyon(misafir1, oda2, 5, 3);
    }
}

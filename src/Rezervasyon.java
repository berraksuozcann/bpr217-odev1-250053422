public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int kisiSayisi;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int kisiSayisi, int geceSayisi) {
        if (misafir == null) {
            throw new IllegalArgumentException("Misafir null olamaz");
        }
        if (oda == null) {
            throw new IllegalArgumentException("Oda null olamaz");
        }
        if (kisiSayisi < 1) {
            throw new IllegalArgumentException("Kisi sayisi en az 1 olmalidir");
        }
        if (kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException("Kisi sayisi odanin kapasitesini asamaz");
        }
        if (geceSayisi < 1 || geceSayisi > 30) {
            throw new IllegalArgumentException("Gece sayisi 1 ile 30 arasinda olmalidir");
        }
        this.misafir = misafir;
        this.oda = oda;
        this.kisiSayisi = kisiSayisi;
        this.geceSayisi = geceSayisi;
    }

    public Misafir getMisafir() { return misafir; }
    public Oda getOda() { return oda; }
    public int getKisiSayisi() { return kisiSayisi; }
    public int getGeceSayisi() { return geceSayisi; }

    public double toplamUcret() {
        double ucret = oda.getGeceFiyati() * geceSayisi;
        if (geceSayisi >= 7) {
            ucret = ucret * 0.90;
        }
        return ucret;
    }

    public void ozetYazdir() {
        System.out.println(misafir.tamAd() + " | Oda: " + oda.getOdaNumarasi()
                + " | Gece: " + geceSayisi + " | Toplam: " + toplamUcret() + " TL");
    }
}

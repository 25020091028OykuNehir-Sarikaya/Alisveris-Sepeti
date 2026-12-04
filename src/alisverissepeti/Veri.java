package alisverissepeti;

import java.util.ArrayList;
import java.util.HashMap;

public class Veri {

    public static class Urun {
        public String ad;
        public String kategori;
        public double fiyat;
        public String resim;

        public Urun(String ad, String kategori, double fiyat, String resim) {
            this.ad = ad;
            this.kategori = kategori;
            this.fiyat = fiyat;
            this.resim = resim;
        }
    }

    public static class SepetKalemi {
        public Urun urun;
        public int adet;

        public SepetKalemi(Urun urun, int adet) {
            this.urun = urun;
            this.adet = adet;
        }
    }

    public static class Siparis {
        public String adSoyad;
        public String adres;
        public String odemeYontemi;
        public ArrayList<SepetKalemi> kalemler;
        public double toplam;

        public Siparis(String adSoyad, String adres, String odemeYontemi,
                       ArrayList<SepetKalemi> kalemler, double toplam) {
            this.adSoyad = adSoyad;
            this.adres = adres;
            this.odemeYontemi = odemeYontemi;
            this.kalemler = kalemler;
            this.toplam = toplam;
        }
    }

    public static ArrayList<Urun> urunler = new ArrayList<>();
    public static ArrayList<SepetKalemi> sepet = new ArrayList<>();
    public static ArrayList<Siparis> siparisler = new ArrayList<>();

    public static String kullanici = "admin";
    public static HashMap<String, String> kullanicilar = new HashMap<>();

    static {
        urunler.add(new Urun("Siyah Tişört", "Giyim", 250, "/alisverissepeti/siyah_tisort_150x150.png"));
        urunler.add(new Urun("Bluetooth kulaklık", "Elektronik", 800, "/alisverissepeti/images.jpg"));
        urunler.add(new Urun("Spor ayakkabı", "Spor", 1200, "/alisverissepeti/ayakkabi.jpg"));

        kullanicilar.put("oykusarikaya", "1234");
    }

    public static void sepeteEkle(Urun urun, int adet) {
        for (SepetKalemi k : sepet) {
            if (k.urun == urun) {
                k.adet += adet;
                return;
            }
        }
        sepet.add(new SepetKalemi(urun, adet));
    }

    public static double genelToplam() {
        double toplam = 0;
        for (SepetKalemi k : sepet) {
            toplam += k.urun.fiyat * k.adet;
        }
        return toplam;
    }

    public static boolean girisKontrol(String kullaniciAdi, String sifre) {
        return sifre.equals(kullanicilar.get(kullaniciAdi));
    }

    public static boolean kayitOl(String kullaniciAdi, String sifre) {
        if (kullanicilar.containsKey(kullaniciAdi)) {
            return false;
        }
        kullanicilar.put(kullaniciAdi, sifre);
        return true;
    }

    // Kargo: sepet boşsa 0, 1500 TL ve üzeri ücretsiz, altı 50 TL
      // Kargo: 900 TL ve üzeri 5 TL, altı 0 TL
    public static double kargo(double araToplam) {
        return araToplam >= 900 ? 5 : 0;
    }
}
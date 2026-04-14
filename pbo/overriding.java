package pbo;

// Kelas Induk
class Hewan {
    void bersuara() {
        System.out.println("Hewan mengeluarkan suara...");
    }
}

// Kelas Anak (Overriding)
class Kucing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Kucing: Meong.. Meong..");
    }
}

// Kelas Anak (Overriding)
class Kambing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Kambing: Mbeeek..");
    }
}

public class overriding {
    public static void main(String[] args) {
        System.out.println("--- Demo Overriding ---");
        
        Hewan hewanUmum = new Hewan();
        Hewan mpus = new Kucing();
        Hewan shaun = new Kambing();

        hewanUmum.bersuara();
        mpus.bersuara();   // Menjalankan versi Kucing
        shaun.bersuara();  // Menjalankan versi Kambing
    }
}
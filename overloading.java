package pbo;

class LayananPesan {
    // Overloading 1: Kirim teks saja
    void kirim(String pesan) {
        System.out.println("Mengirim SMS: " + pesan);
    }

    // Overloading 2: Kirim teks dan nomor tujuan
    void kirim(String pesan, String tujuan) {
        System.out.println("Mengirim WA ke " + tujuan + ": " + pesan);
    }
}

public class overloading {
    public static void main(String[] args) {
        LayananPesan lp = new LayananPesan();
        
        System.out.println("--- Demo Overloading ---");
        lp.kirim("Halo, apa kabar?");
        lp.kirim("Tugas sudah selesai", "08123456789");
    }
}
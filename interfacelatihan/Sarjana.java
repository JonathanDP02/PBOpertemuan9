package interfacelatihan;

public class Sarjana extends Mahasiswa implements ICumlaude, IBerprestasi {

    public Sarjana(String nama) {
        super(nama);
    }

    @Override
    public void lulus() {
       System.out.println("Aku sudah menyelesaikan SKRIPSI");
    }

    @Override
    public void meraihIPKTinggi() {
        System.out.println("IPK-ku lebih dari 3,51");
    }

    @Override
    public void menjuaraiKompetisi() {
        System.out.println("Aku menjuarai kompetisi TINGKAT NASIONAL");
    }

    @Override
    public void membuatPublikasiIlmiah() {
        System.out.println("Aku menerbitkan artikel di jurnal TINGKAT NASIONAL");
    }
    }
    


package Pertemuan07;

public class taskcallFrameReference {
    public static void tampilkanTiket(String film, String studio, String jadwal) {
        System.out.println("Film    : " + film);
        System.out.println("Studio  : " + studio);
        System.out.println("Jadwal  : " + jadwal);
        return;
    }
    public static void main(String[] args) {

        String namaFilm = new String("Avengers");
        String namaStudio = new String("Studio 2");
        String waktuTayang = new String("19.00 WIB");

        tampilkanTiket(namaFilm, namaStudio, waktuTayang);

        return;
    }
}

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Locale;

public class PerhitunganHariHelper {

    // Menghitung jumlah hari, hari pertama, hari terakhir, dan apakah kabisat
    public static HasilHari hitungJumlahHari(int bulan, int tahun) {
        LocalDate tanggal = LocalDate.of(tahun, bulan, 1);
        int jumlahHari = tanggal.lengthOfMonth();
        boolean kabisat = tanggal.isLeapYear();

        DayOfWeek hariPertama = tanggal.getDayOfWeek();
        DayOfWeek hariTerakhir = tanggal.withDayOfMonth(jumlahHari).getDayOfWeek();

        Locale lokalID = new Locale("id", "ID");
        String namaBulan = tanggal.getMonth().getDisplayName(TextStyle.FULL, lokalID);
        String namaHariPertama = hariPertama.getDisplayName(TextStyle.FULL, lokalID);
        String namaHariTerakhir = hariTerakhir.getDisplayName(TextStyle.FULL, lokalID);

        return new HasilHari(namaBulan, jumlahHari, namaHariPertama, namaHariTerakhir, kabisat);
    }

    // Inner class untuk menampung hasil
    public static class HasilHari {
        public String namaBulan;
        public int jumlahHari;
        public String hariPertama;
        public String hariTerakhir;
        public boolean kabisat;

        public HasilHari(String namaBulan, int jumlahHari, String hariPertama, String hariTerakhir, boolean kabisat) {
            this.namaBulan = namaBulan;
            this.jumlahHari = jumlahHari;
            this.hariPertama = hariPertama;
            this.hariTerakhir = hariTerakhir;
            this.kabisat = kabisat;
        }
    }

    // Menghitung selisih antara dua tanggal
    public static long hitungSelisihHari(Date tgl1, Date tgl2) {
        if (tgl1 == null || tgl2 == null) return -1;
        LocalDate d1 = tgl1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate d2 = tgl2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }
}

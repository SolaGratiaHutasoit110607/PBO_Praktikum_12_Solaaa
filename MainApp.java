import java.util.ArrayList;

public class MainApp {

    public static void main(String[] args) {

        HeroDAO dao = new HeroDAO();

        System.out.println("===== DATA AWAL =====");

        ArrayList<Hero> data = dao.ambilSemuaHero();

        for (Hero h : data) {
            System.out.println(
                    h.id + " | " +
                    h.nama + " | " +
                    h.level
            );
        }

        System.out.println();

        dao.updateLevel(1, 100);

        dao.hapusHero(2);

        System.out.println();
        System.out.println("===== DATA TERBARU =====");

        data = dao.ambilSemuaHero();

        for (Hero h : data) {
            System.out.println(
                    h.id + " | " +
                    h.nama + " | " +
                    h.level
            );
        }
    }
}
import java.sql.*;
import java.util.ArrayList;

public class HeroDAO {

    Connection conn;

    public HeroDAO() {
        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost/database_hero",
                    "root",
                    ""
            );

            System.out.println("Database Connected");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public ArrayList<Hero> ambilSemuaHero() {

        ArrayList<Hero> daftar = new ArrayList<>();

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM hero"
            );

            while (rs.next()) {

                Hero h = new Hero(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getInt("level")
                );

                daftar.add(h);
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return daftar;
    }

    public void updateLevel(int id_target, int level_baru) {

        try {

            String sql =
                    "UPDATE hero SET level = ? WHERE id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);
            ps.setInt(1, level_baru);
            ps.setInt(2, id_target);

            int hasil = ps.executeUpdate();

            if (hasil > 0) {
                System.out.println("Level hero berhasil diupdate.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void hapusHero(int id_target) {

        try {

            String sql =
                    "DELETE FROM hero WHERE id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, id_target);

            int hasil = ps.executeUpdate();

            if (hasil > 0) {
                System.out.println("Hero berhasil dihapus.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
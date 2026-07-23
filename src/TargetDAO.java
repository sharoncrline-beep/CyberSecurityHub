import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TargetDAO {

public void simpanTarget(Target t) {

        //! [UAS] - Bukti Pemahaman : PreparedStatement dipakai (bukan Statement biasa)
        //! agar nilai input aman dari SQL Injection lewat tanda "?" sebagai placeholder
        String sql = "INSERT INTO bounty_list (nama_target, harga_bounty) VALUES (?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getNamaTarget());
            ps.setInt(2, t.getHargaBounty());
            ps.executeUpdate();

            SecurityLogger.getInstance().catatLog(
                    "INSERT target baru: " + t.getNamaTarget() + " (Bounty: " + t.getHargaBounty() + ")"
            );

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Target> getAllTarget() {
        List<Target> daftarTarget = new ArrayList<>();
        String sql = "SELECT id, nama_target, harga_bounty FROM bounty_list ORDER BY id ASC";

        try (Connection conn = KoneksiDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Target t = new Target(
                        rs.getInt("id"),
                        rs.getString("nama_target"),
                        rs.getInt("harga_bounty")
                );
                daftarTarget.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftarTarget;
    }
}
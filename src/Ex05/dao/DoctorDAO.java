package Ex05.dao;



import Ex05.model.Doctor;
import Ex05.util.DBContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DoctorDAO {

    public void getAllDoctors() {
        String sql = "SELECT * FROM Doctors";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("\n--- DANH SÁCH BÁC SĨ ---");
            boolean isEmpty = true;
            while (rs.next()) {
                isEmpty = false;
                System.out.println("Mã BS: " + rs.getString("doctor_id") +
                        " | Họ tên: " + rs.getString("full_name") +
                        " | Chuyên khoa: " + rs.getString("specialty"));
            }
            if (isEmpty) System.out.println("Chưa có bác sĩ nào trong hệ thống.");

        } catch (SQLException e) {
            System.out.println(" Lỗi truy xuất: " + e.getMessage());
        }
    }

    public boolean addDoctor(Doctor doctor) {
        String sql = "INSERT INTO Doctors (doctor_id, full_name, specialty) VALUES (?, ?, ?)";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctor.getDoctorId());
            pstmt.setString(2, doctor.getFullName());
            pstmt.setString(3, doctor.getSpecialty());

            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            if (e.getSQLState() != null && e.getSQLState().startsWith("23")) {
                System.out.println(" Lỗi: Mã bác sĩ '" + doctor.getDoctorId() + "' đã tồn tại!");
            } else {
                System.out.println(" Lỗi thêm dữ liệu (có thể do nhập quá dài): " + e.getMessage());
            }
            return false;
        }
    }

    public void getStatsBySpecialty() {
        String sql = "SELECT specialty, COUNT(doctor_id) AS total FROM Doctors GROUP BY specialty";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("\n--- THỐNG KÊ CHUYÊN KHOA ---");
            while (rs.next()) {
                System.out.println("Khoa: " + rs.getString("specialty") +
                        " - Số lượng BS: " + rs.getInt("total"));
            }

        } catch (SQLException e) {
            System.out.println(" Lỗi thống kê: " + e.getMessage());
        }
    }
}

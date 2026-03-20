import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

// Phân tích nguyên nhân:
// 1. Luồng thực thi bị bẻ cong: Khi nối chuỗi trực tiếp, biến patientName = "' OR '1'='1" được ghép thẳng vào câu lệnh SQL gốc.
// Câu lệnh hoàn chỉnh sẽ biến thành: SELECT * FROM Patients WHERE full_name = '' OR '1'='1'
// 2. Tại sao luôn đúng (true): Mệnh đề WHERE lúc này gồm 2 vế nối với nhau bằng toán tử OR. 
// Vế trái (full_name = '') có thể sai, nhưng vế phải ('1'='1') thì luôn luôn đúng. 
// Theo nguyên tắc logic (Sai OR Đúng = Đúng), toàn bộ điều kiện WHERE bị ép trở thành TRUE cho mọi dòng dữ liệu. 
// Hậu quả là MySQL bỏ qua việc lọc tên, lôi toàn bộ dữ liệu trong bảng Patients ra ngoài, gây rò rỉ thông tin nghiêm trọng.

// Viết lại code:

public class Ex04 {

    // Phương thức tra cứu bệnh nhân an toàn (chống SQL Injection cơ bản bằng Statement)
    public void searchPatientSafe(String patientName, Statement stmt) {
        ResultSet rs = null;
        try {
            // Xử lý đầu vào: Kiểm tra và loại bỏ các ký tự đặc biệt nguy hiểm do hacker tiêm vào
            // Loại bỏ dấu nháy đơn ('), dấu chấm phẩy (;), và gạch ngang chú thích (--)
            String safePatientName = patientName.replace("'", "")
                    .replace(";", "")
                    .replace("--", "");

            // Nối chuỗi bằng từ khóa đã được "lọc sạch"
            String sql = "SELECT * FROM Patients WHERE full_name = '" + safePatientName + "'";

            rs = stmt.executeQuery(sql);

            System.out.println("--- KẾT QUẢ TRA CỨU ---");
            boolean hasData = false;

            while (rs.next()) {
                hasData = true;
                // Giả sử bảng có cột full_name
                System.out.println("Hồ sơ bệnh nhân: " + rs.getString("full_name"));
            }

            if (!hasData) {
                System.out.println("Không tìm thấy bệnh nhân nào khớp với từ khóa.");
            }

        } catch (SQLException e) {
            System.out.println(" Lỗi truy vấn: " + e.getMessage());
        } finally {
            // Giữ thói quen tốt: Đóng ResultSet trong finally
            try {
                if (rs != null && !rs.isClosed()) rs.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
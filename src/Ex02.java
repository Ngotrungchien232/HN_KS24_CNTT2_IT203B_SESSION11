import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

// Phân tích nguyên nhân:
// Lệnh if là cấu trúc rẽ nhánh, chỉ kiểm tra điều kiện và thực thi đúng 1 lần. 
// Do đó, nó chỉ lấy được dòng dữ liệu đầu tiên (thuốc đầu tiên) rồi chương trình kết thúc.
// Về con trỏ (Cursor) của ResultSet: Ban đầu con trỏ nằm trước dòng đầu tiên. 
// Mỗi lần gọi rs.next(), con trỏ sẽ dịch chuyển xuống 1 dòng. 
// Để duyệt toàn bộ bảng, bắt buộc phải dùng vòng lặp while để liên tục gọi rs.next() ép con trỏ chạy đến khi hết dữ liệu (trả về false).

// Viết lại code:

public class Ex02 {

    // Phương thức in danh mục thuốc (Giả sử đã được truyền vào Connection từ trước)
    public void printPharmacyCatalogue(Connection conn) {
        Statement stmt = null;
        ResultSet rs = null;

        try {
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT medicine_name, stock FROM Pharmacy");

            System.out.println("--- DANH MỤC THUỐC TRONG KHO ---");
            boolean hasData = false;

            // Sử dụng vòng lặp while để in ra toàn bộ danh sách thuốc
            while (rs.next()) {
                hasData = true;
                String medName = rs.getString("medicine_name");
                int stock = rs.getInt("stock");

                System.out.println("Thuốc: " + medName + " | Tồn kho: " + stock);
            }

            // Xử lý trường hợp không có thuốc nào trong kho
            if (!hasData) {
                System.out.println("Kho hiện tại đang trống!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Đóng tài nguyên ResultSet và Statement
            try {
                if (rs != null && !rs.isClosed()) rs.close();
                if (stmt != null && !stmt.isClosed()) stmt.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
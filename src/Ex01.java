import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

import java.sql.Statement;


    // Phân tích nguyên nhân
    // việc khởi tạo kết nối liên tục mà không có cơ chế Close sẽ dẫn đến việc tài nguyên hệ thống bị tiêu tốn quá mức
    // Nếu mở mà không đóng các kết nối cũ sẽ liên tục chiếm tài nguyên, dẫn đến việc hệ thống trở nên chậm chạp hoặc thậm chí bị treo do thiếu tài nguyên để xử lý các yêu cầu mới.
    // Để khắc phục vấn đề này, cần đảm bảo rằng mỗi kết nối được đóng đúng cách sau khi sử dụng. Điều này có thể được thực hiện bằng cách sử dụng các khối try-with-resources hoặc đảm bảo rằng phương thức close() được gọi trong khối finally để đảm bảo rằng tài nguyên được giải phóng ngay cả khi có lỗi xảy ra trong quá trình sử dụng kết nối.

    // viết lại code


    public class Ex01 {
        //  Sử dụng hằng số cho cấu hình (không khai báo cứng trong hàm)
        private static final String URL = "jdbc:mysql://192.168.1.10:3306/Hospital_DB";
        private static final String USER = "root";
        private static final String PASS = "14102005";

        //  Phương thức lấy kết nối
        public Connection getHospitalConn() {
            try {
                return DriverManager.getConnection(URL, USER, PASS);
            } catch (SQLException e) {
                e.printStackTrace();
                return null;
            }
        }

        //  Phương thức truy vấn mẫu đảm bảo đóng kết nối trong finally
        public void executeQueryExample() {
            Connection conn = null;
            Statement stmt = null;

            try {
                // Xin cấp kết nối
                conn = this.getHospitalConn();
                stmt = conn.createStatement();

                System.out.println("Đang thực hiện truy vấn hồ sơ bệnh nhân...");
                // (Các logic truy vấn SQL sẽ nằm ở đây)

            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                // Đảm bảo mọi kết nối ĐỀU PHẢI ĐÓNG trong khối finally
                try {
                    if (stmt != null && !stmt.isClosed()) stmt.close();
                    if (conn != null && !conn.isClosed()) {
                        conn.close();
                        System.out.println("Đã đóng kết nối an toàn.");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }

    }



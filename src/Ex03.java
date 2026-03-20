import java.sql.Statement;
import java.sql.SQLException;

// Phân tích nguyên nhân:
// 1. Giá trị trả về của executeUpdate(): Phương thức này không trả về một bảng kết quả (ResultSet) mà trả về một số nguyên (int). Số nguyên này đại diện cho "số lượng dòng (rows) bị tác động" bởi câu lệnh SQL (INSERT, UPDATE, DELETE).
// 2. Vấn đề hiện tại: Khi thực thi lệnh UPDATE với một mã giường không tồn tại (như Bed_999), cú pháp SQL vẫn hoàn toàn hợp lệ, không có lỗi gì xảy ra cả. Tuy nhiên, MySQL tìm không thấy giường nào khớp mã đó, nên số dòng được cập nhật là 0. Đoạn code cũ không kiểm tra điều này mà in thẳng ra "Thành công", gây ra hiểu lầm.
// 3. Cách khắc phục: Ta cần gán kết quả của executeUpdate() vào một biến (ví dụ: rowsAffected). Nếu rowsAffected > 0, tức là có giường được cập nhật. Nếu rowsAffected == 0, ta báo lỗi "Mã giường không tồn tại".

// Viết lại code:

public class Ex03 {

    // Phương thức cập nhật trạng thái giường bệnh
    public void updateBedStatus(String inputId, Statement stmt) {
        try {
            // Lưu ý: Thêm cặp nháy đơn '' bao quanh inputId vì mã giường (VD: Bed_999) là kiểu chuỗi (String)
            String sql = "UPDATE Beds SET bed_status = 'Occupied' WHERE bed_id = '" + inputId + "'";

            // Hứng giá trị trả về để kiểm tra số dòng bị tác động
            int rowsAffected = stmt.executeUpdate(sql);

            // Kiểm tra và phản hồi chính xác cho y tá
            if (rowsAffected > 0) {
                System.out.println(" Đã cập nhật trạng thái giường bệnh thành công!");
            } else {
                System.out.println(" Lỗi: Mã giường '" + inputId + "' này không tồn tại trong hệ thống!");
            }

        } catch (SQLException e) {
            System.out.println(" Lỗi thao tác cơ sở dữ liệu: " + e.getMessage());
        }
    }
}
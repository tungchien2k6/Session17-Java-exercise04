import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private static final String URL = "jdbc:postgresql://localhost:5432/shop_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "S1mpL0rd";   // ← Thay bằng mật khẩu của bạn

    // ====================== THÊM SẢN PHẨM ======================
    public boolean addProduct(Product product) {
        String sql = "INSERT INTO products (name, price) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, product.getName());
            stmt.setDouble(2, product.getPrice());
            stmt.executeUpdate();
            System.out.println("Thêm sản phẩm thành công!");
            return true;

        } catch (SQLException e) {
            if (e.getMessage().contains("unique constraint")) {
                System.out.println("Sản phẩm này đã tồn tại!");
            } else {
                System.out.println("Lỗi khi thêm sản phẩm: " + e.getMessage());
            }
            return false;
        }
    }

    // ====================== THÊM KHÁCH HÀNG ======================
    public boolean addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (name, email) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, customer.getName());
            stmt.setString(2, customer.getEmail());
            stmt.executeUpdate();
            System.out.println("Thêm khách hàng thành công!");
            return true;

        } catch (SQLException e) {
            if (e.getMessage().contains("unique constraint")) {
                System.out.println("Email này đã tồn tại!");
            } else {
                System.out.println("Lỗi khi thêm khách hàng: " + e.getMessage());
            }
            return false;
        }
    }

    // ====================== TẠO ĐƠN HÀNG ======================
    public void createOrder(int customerId, double totalAmount) {
        String sql = "INSERT INTO orders (customer_id, total_amount) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customerId);
            stmt.setDouble(2, totalAmount);
            stmt.executeUpdate();
            System.out.println("Tạo đơn hàng thành công! Tổng tiền: " + totalAmount + " VND");

        } catch (SQLException e) {
            System.out.println("Lỗi khi tạo đơn hàng: " + e.getMessage());
        }
    }

    // ====================== HIỂN THỊ TẤT CẢ ĐƠN HÀNG ======================
    public void listAllOrders() {
        String sql = """
            SELECT o.id, c.name as customer_name, o.order_date, o.total_amount 
            FROM orders o 
            LEFT JOIN customers c ON o.customer_id = c.id 
            ORDER BY o.id DESC
            """;

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n=== DANH SÁCH ĐƠN HÀNG ===");
            boolean hasOrder = false;

            while (rs.next()) {
                hasOrder = true;
                System.out.printf("ID: %-4d | Khách hàng: %-20s | Ngày: %s | Tổng tiền: %.0f VND%n",
                        rs.getInt("id"),
                        rs.getString("customer_name") != null ? rs.getString("customer_name") : "Không rõ",
                        rs.getDate("order_date"),
                        rs.getDouble("total_amount"));
            }

            if (!hasOrder) {
                System.out.println("Chưa có đơn hàng nào. Hãy tạo đơn hàng trước (chức năng 3).");
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi hiển thị đơn hàng: " + e.getMessage());
        }
    }

    // ====================== XEM ĐƠN HÀNG THEO KHÁCH HÀNG ======================
    public void getOrdersByCustomer(int customerId) {
        String sql = """
            SELECT o.id, c.name as customer_name, o.order_date, o.total_amount 
            FROM orders o 
            JOIN customers c ON o.customer_id = c.id 
            WHERE o.customer_id = ? 
            ORDER BY o.id DESC
            """;

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n=== ĐƠN HÀNG CỦA KHÁCH HÀNG ID " + customerId + " ===");
                boolean hasOrder = false;

                while (rs.next()) {
                    hasOrder = true;
                    System.out.printf("ID: %-4d | Ngày: %s | Tổng tiền: %.0f VND%n",
                            rs.getInt("id"),
                            rs.getDate("order_date"),
                            rs.getDouble("total_amount"));
                }

                if (!hasOrder) {
                    System.out.println("Khách hàng này chưa có đơn hàng nào.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy đơn hàng theo khách hàng: " + e.getMessage());
        }
    }
}
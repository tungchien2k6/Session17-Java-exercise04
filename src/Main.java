import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = getValidChoice(scanner);

            try {
                switch (choice) {
                    case 1:
                        addProductMenu(manager, scanner);
                        break;
                    case 2:
                        addCustomerMenu(manager, scanner);
                        break;
                    case 3:
                        createOrderMenu(manager, scanner);
                        break;
                    case 4:
                        manager.listAllOrders();
                        break;
                    case 5:
                        getOrdersByCustomerMenu(manager, scanner);
                        break;
                    case 0:
                        System.out.println("Cảm ơn bạn đã sử dụng chương trình quản lý đơn hàng!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (Exception e) {
                System.out.println("Lỗi nhập liệu: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("          QUẢN LÝ ĐƠN HÀNG - SHOP DB");
        System.out.println("=".repeat(60));
        System.out.println("1. Thêm sản phẩm mới");
        System.out.println("2. Thêm khách hàng mới");
        System.out.println("3. Tạo đơn hàng mới");
        System.out.println("4. Hiển thị tất cả đơn hàng");
        System.out.println("5. Xem đơn hàng theo khách hàng");
        System.out.println("0. Thoát chương trình");
        System.out.println("=".repeat(60));
        System.out.print("Nhập lựa chọn: ");
    }

    private static int getValidChoice(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Vui lòng nhập số hợp lệ: ");
            }
        }
    }

    // ====================== THÊM SẢN PHẨM ======================
    private static void addProductMenu(OrderManager manager, Scanner scanner) {
        System.out.print("Nhập tên sản phẩm: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Tên sản phẩm không được để trống!");
            return;
        }

        System.out.print("Nhập giá sản phẩm: ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        Product product = new Product(name, price);
        manager.addProduct(product);
    }

    // ====================== THÊM KHÁCH HÀNG ======================
    private static void addCustomerMenu(OrderManager manager, Scanner scanner) {
        System.out.print("Nhập tên khách hàng: ");
        String name = scanner.nextLine().trim();

        System.out.print("Nhập email khách hàng: ");
        String email = scanner.nextLine().trim();

        if (name.isEmpty() || email.isEmpty()) {
            System.out.println("Tên và email không được để trống!");
            return;
        }

        Customer customer = new Customer(name, email);
        manager.addCustomer(customer);
        System.out.println("Thêm khách hàng thành công!");
    }

    // ====================== TẠO ĐƠN HÀNG ======================
    private static void createOrderMenu(OrderManager manager, Scanner scanner) {
        System.out.print("Nhập ID khách hàng: ");
        int customerId = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Nhập tổng tiền đơn hàng: ");
        double totalAmount = Double.parseDouble(scanner.nextLine().trim());

        manager.createOrder(customerId, totalAmount);
    }

    // ====================== XEM ĐƠN HÀNG THEO KHÁCH HÀNG ======================
    private static void getOrdersByCustomerMenu(OrderManager manager, Scanner scanner) {
        System.out.print("Nhập ID khách hàng: ");
        int customerId = Integer.parseInt(scanner.nextLine().trim());

        manager.getOrdersByCustomer(customerId);
    }
}
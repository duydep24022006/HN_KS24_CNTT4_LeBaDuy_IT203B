package SS5.KT;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();

        while (true) {
            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.println("=============================================");
            System.out.print("Lựa chọn của bạn: ");
            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Quantity: ");
                        int quantity = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Category: ");
                        String category = sc.nextLine();

                        Product p = new Product(id, name, price, quantity, category);

                        service.addProduct(p);
                        System.out.println("Thêm thành công!");
                        break;

                    case 2:
                        service.displayProducts();
                        break;

                    case 3:
                        System.out.print("ID: ");
                        int updateId = sc.nextInt();

                        System.out.print(" Quantity: ");
                        int newQty = sc.nextInt();

                        service.updateQuantity(updateId, newQty);
                        System.out.println("Thay đổi thành công!");
                        break;

                    case 4:
                        service.deleteOutOfStock();
                        System.out.println("Xóa sản phẩm hết thành công!");
                        break;

                    case 5:
                        System.exit(0);

                    default:
                        System.out.println("Lựa chonjn không đúng!");

                }

            } catch (InvalidProductException e) {
                System.out.println("Error: " + e.getMessage());
            }

        }

    }
}

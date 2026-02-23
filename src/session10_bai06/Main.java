package session10_bai06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 20000000));
        products.add(new Product("Phone", 15000000));
        products.add(new Product("Mouse", 500000));
        products.add(new Product("Keyboard", 1000000));

        System.out.println("===== Danh sách ban đầu =====");
        printList(products);

        // =====================================================
        // 1. Sắp xếp theo giá tăng dần - dùng Anonymous Class
        // =====================================================

        Collections.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.getPrice(), p2.getPrice());
            }
        });

        System.out.println("\n===== Sắp xếp theo GIÁ tăng dần (Anonymous Class) =====");
        printList(products);


        // =====================================================
        // 2️. Sắp xếp theo tên A-Z - dùng Lambda Expression
        // =====================================================

        Collections.sort(products, (p1, p2) ->
                p1.getName().compareTo(p2.getName())
        );

        System.out.println("\n===== Sắp xếp theo TÊN A-Z (Lambda) =====");
        printList(products);
    }

    // Anonymous Class được sử dụng khi cần triển khai đầy đủ một class ẩn danh.
    // Trường hợp bắt buộc dùng Anonymous Class thay vì Lambda:
    // - Khi interface có nhiều hơn 1 phương thức abstract
    // - Khi cần thêm thuộc tính (field) hoặc phương thức nội bộ
    // Lambda chỉ áp dụng cho Functional Interface (1 abstract method).
    public static void printList(List<Product> products) {
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
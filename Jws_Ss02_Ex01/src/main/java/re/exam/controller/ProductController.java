package re.exam.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    // Ở phiên bản ban đầu, phương thức getHotProducts() trả về kiểu String
    // và sử dụng products.toString(). Kết quả của toString() chỉ là chuỗi
    // mô tả danh sách object theo kiểu Java, không theo chuẩn JSON.
    //
    // Khi đó, Spring Boot xem đây là plain text và không kích hoạt cơ chế
    // chuyển đổi đối tượng Java sang JSON. Vì vậy phía client nhận được
    // dữ liệu không đúng định dạng JSON, dẫn tới không parse được.
    //
    // Để Spring Boot tự động serialize thành JSON hợp lệ, ta cần trả về
    // trực tiếp danh sách đối tượng List<Product> thay vì String.

    static class Product {
        private String id;
        private String name;
        private double price;

        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    @GetMapping("/hot")
    public List<Product> getHotProducts() {

        List<Product> products = new ArrayList<>();

        products.add(
                new Product("HP001", "Ly giữ nhiệt 'Dev Life'", 159000)
        );

        products.add(
                new Product("HP002", "Sticker pack 'Debug Mode'", 49000)
        );

        products.add(
                new Product("HP003", "Sổ tay 'Daily Standup Notes'", 79000)
        );

        return products;
    }
}

package jdbcdao.jee101;

import jdbcdao.jee101.dao.entities.Product;
import jdbcdao.jee101.dao.repositories.ProductRepository;
import jdbcdao.jee101.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Jee101Application implements CommandLineRunner {

    @Autowired //ApplicationContext
    //private ProductRepository productRepository;
    private ProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(Jee101Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        productService.addProduct(new Product(null, "Écran Asus ROG", "27 pouces, 240Hz, 1ms", 450.0));
        productService.addProduct(new Product(null, "RTX 4080 Super", "Nvidia Founders Edition 16Go", 1150.0));
        productService.addProduct(new Product(null, "Casque SteelSeries", "Arctis Nova Pro Wireless", 350.0));
        productService.addProduct(new Product(null, "Chaise Secretlab", "Titan Evo 2024 Series", 550.0));
        productService.addProduct(new Product(null, "Micro Shure SM7B", "Le micro préféré des streamers", 390.0));
    }
}

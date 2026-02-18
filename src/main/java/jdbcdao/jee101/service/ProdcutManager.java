package jdbcdao.jee101.service;

import jdbcdao.jee101.dao.entities.Product;
import jdbcdao.jee101.dao.repositories.ProductRepository;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdcutManager implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Integer id) {
//        Product product = productRepository.findById(id).get();
//        product.setName("");
        return productRepository.findById(id).get();
    }

    @Override
    public Product addProduct(Product product) {
        if (product.getPrice() > 0 && product.getName().length() > 1) {
            return productRepository.save(product);
        } else {
            return null;
        }

    }

    @Override
    public Product updateProduct(Product product) {
        if (product.getId() == null || productRepository.findById(product.getId()).get() == null) {
            return null;
        }
        if (product.getPrice() > 0 && product.getName().length() > 1) {
            return productRepository.save(product);
        } else {
            return null;
        }
    }

    @Override
    public boolean deleteProductById(Integer id) {
        productRepository.deleteById(id);
        try {
            productRepository.findById(id).get();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteProduct(Product product) {
        return deleteProductById(product.getId());
    }

    @Override
    public List<Product> searchProduct(String keyword) {
        return productRepository.findByNameOrDescriptionContains(keyword, keyword);
    }
}
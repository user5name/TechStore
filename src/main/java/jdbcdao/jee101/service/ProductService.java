package jdbcdao.jee101.service;

import jdbcdao.jee101.dao.entities.Product;

import java.util.List;

public interface ProductService {

    public List<Product> getAllProducts();
    public Product getProductById(Integer id);
    public Product addProduct(Product product);
    public Product updateProduct(Product product);
    public boolean deleteProductById(Integer id);
    public boolean deleteProduct(Product product);
    public List<Product> searchProduct(String keyword);
//....
}

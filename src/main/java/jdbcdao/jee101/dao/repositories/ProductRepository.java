package jdbcdao.jee101.dao.repositories;

import jdbcdao.jee101.dao.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository
        extends JpaRepository<Product, Integer> {

    List<Product> findByNameOrDescriptionContains(String keyword1, String keyword2);

//    List<Product> findByNameOrDescription (String rter, String awet);
//    List<Product> findByNameContains(String sdafaewg);
}

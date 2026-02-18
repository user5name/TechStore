package jdbcdao.jee101.dao.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
//@Table(name = "produits")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    //    @Column(unique = true,
//            nullable = false,
//            length = 100)
    private String name;
    private String description;
    private double price;
}

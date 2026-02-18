package jdbcdao.jee101.web;

import jdbcdao.jee101.dao.entities.Product;
import jdbcdao.jee101.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/products")
    public String getProducts(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "products";
    }

    @GetMapping("/ajouterproduit")
    public String ajouterproduit(Model model) {
        model.addAttribute("produit", new Product());
        return "ajouterproduit";
    }

    @PostMapping("/ajouter")
    public String ajouterProduitAction(Model model,
                                       @RequestParam(name = "title") String title,
                                       @RequestParam(name = "designation") String designation,
                                       @RequestParam(name = "prix") double prix) {
        Product produit = new Product(null, title, designation, prix);
        Product savedProduct = productService.addProduct(produit);
        if (savedProduct == null) {
            model.addAttribute("message", "Validation failed: Price must be > 0.");
            return "error";
        }
        return "redirect:/products";
    }

    // Suppression via POST pour ton formulaire HTML
    @PostMapping("/deleteProduit")
    public String deleteProduct(@RequestParam(name = "id") Integer id) {
        productService.deleteProductById(id);
        return "redirect:/products";
    }

    @GetMapping("/updateProduct")
    public String updateProduct(Model model, @RequestParam(name = "id") Integer id) {
        Product product = productService.getProductById(id);
        if (product == null) return "error";
        model.addAttribute("produitAModifier", product);
        return "updateProduct";
    }

    @PostMapping("/update")
    public String updateProduitAction(@RequestParam(name = "id") Integer id,
                                      @RequestParam(name = "title") String title,
                                      @RequestParam(name = "designation") String designation,
                                      @RequestParam(name = "prix") double prix) {
        // L'ID permet à JPA de savoir qu'il s'agit d'une mise à jour (UPDATE)
        Product produit = new Product(id, title, designation, prix);
        productService.updateProduct(produit);
        return "redirect:/products";
    }

    @PostMapping("/rechercher")
    public String findByNameOrDesc(Model model, @RequestParam(name = "keyword") String keyword) {
        List<Product> products = productService.searchProduct(keyword);
        model.addAttribute("products", products);
        return "products";
    }
} // Cette accolade fermante à la ligne 93 règle ton erreur de parsing !
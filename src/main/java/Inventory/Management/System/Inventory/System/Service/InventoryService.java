package Inventory.Management.System.Inventory.System.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Inventory.Management.System.Inventory.System.Model.Product;
import Inventory.Management.System.Inventory.System.Repository.ProductRepository;

@Service
public class InventoryService {

    @Autowired
    private ProductRepository repository;

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getProductList() {
        return repository.findAll();
    }

    public void deleteProduct(String id) {
        repository.deleteById(id);
    }
}
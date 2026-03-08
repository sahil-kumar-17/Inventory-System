package Inventory.Management.System.Inventory.System.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Inventory.Management.System.Inventory.System.Model.Product;
import Inventory.Management.System.Inventory.System.Service.InventoryService;

@RestController
@RequestMapping("/products")
public class InventoryController {

    @Autowired
    private InventoryService service;

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping("/view")
    public List<Product> showProducts() {
        return service.getProductList();
    }

    @DeleteMapping("/remove/{id}")
    public void removeProduct(@PathVariable String id) {
        service.deleteProduct(id);
    }
}
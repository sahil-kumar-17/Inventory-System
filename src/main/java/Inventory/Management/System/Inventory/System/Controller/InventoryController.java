package Inventory.Management.System.Inventory.System.Controller;

import Inventory.Management.System.Inventory.System.Model.Product;
import Inventory.Management.System.Inventory.System.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InventoryController {
    @Autowired
    private InventoryService service;

    @RequestMapping("/")
    public String home() {
        return "This is Home Section";
    }

    @RequestMapping(value = "add", method = RequestMethod.POST)
    public void add(@RequestBody Product product) {
        service.add_product(product);
    }

    @RequestMapping(value = "view", method = RequestMethod.GET)
    public List<Product> show_Product() {
        return service.get_product_list();
    }

    @RequestMapping(value = "/{id}/quantity", method = RequestMethod.PATCH)
    public String updateQuantity(@PathVariable int id, @RequestParam int newProductquantity) {
        boolean updated = service.updateQuantity(id, newProductquantity);
        if (updated) {
            return "Product's Quantity Updated Successfully";
        }
        return "Product not found";
    }

    @RequestMapping(value = "/{id}/price", method = RequestMethod.PATCH)
    public String updatePrice(@PathVariable int id, @RequestParam int newProductprice) {
        boolean updated = service.updatePrice(id, newProductprice);
        if (updated) {
            return "Product's Price Updated Successfully";
        }
        return "Product not found";
    }

    @RequestMapping(value = "remove/{id}", method = RequestMethod.DELETE)
    public String removeProduct(@PathVariable int id) {
        boolean updated = service.removeProduct(id);
        if (updated) {
            return "Product Removed Successfully";
        }
        return "Product not found";
    }


}

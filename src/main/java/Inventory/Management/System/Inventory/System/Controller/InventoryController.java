package Inventory.Management.System.Inventory.System.Controller;

import Inventory.Management.System.Inventory.System.Model.Product;
import Inventory.Management.System.Inventory.System.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class InventoryController {
    @Autowired
    private InventoryService service;
    @RequestMapping("/")
    public String home() {
        return "This is Home Section";
    }
    @RequestMapping(value = "add",method = RequestMethod.POST)
    public void add(@RequestBody Product product) {
        service.add_product(product);
    }

    @RequestMapping(value = "view",method = RequestMethod.GET)
    public List<Product> show_Product(){
        return service.get_product_list();
    }
}

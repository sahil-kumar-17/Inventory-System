package Inventory.Management.System.Inventory.System.Service;
import Inventory.Management.System.Inventory.System.Model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryService {
    List<Product> productList = new ArrayList<>();

    public void add_product(Product product ){
        productList.add(product);
    }
    public List<Product> get_product_list(){
        return productList;
    }
}

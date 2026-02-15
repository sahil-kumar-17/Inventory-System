package Inventory.Management.System.Inventory.System.Service;

import Inventory.Management.System.Inventory.System.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryService {
    List<Product> productList = new ArrayList<>();

    public void add_product(Product product) {
        productList.add(product);
    }

    public List<Product> get_product_list() {
        return productList;
    }

    public boolean updateQuantity(int id, int newquantity) {
        for (Product item : productList) {
            if (item.getId() == id) {
                item.setQuantity(newquantity);
                System.out.println("Product's Quantity Updated Successfully");
                return true;
            }
        }
        return false;
    }

    public boolean updatePrice(int id, double newPrice) {
        for (Product item : productList) {
            if (item.getId() == id) {
                item.setPrice(newPrice);
                System.out.println("Product's Price Updated successfully");
                return true;
            }
        }
        return false;
    }

    public boolean removeProduct(int id) {
        return productList.removeIf(product -> product.getId()==id);
    }
}

package Inventory.Management.System.Inventory.System.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import Inventory.Management.System.Inventory.System.Model.Product;

public interface ProductRepository extends MongoRepository<Product, String> {

}
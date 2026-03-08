package Inventory.Management.System.Inventory.System.Repository;

import Inventory.Management.System.Inventory.System.Model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

    User findByUsername(String username);

}
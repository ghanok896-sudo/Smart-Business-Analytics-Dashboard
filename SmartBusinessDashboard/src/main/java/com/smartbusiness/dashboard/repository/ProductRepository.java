package com.smartbusiness.dashboard.repository;

import org.springframework.data.jpa.repository.*;
import com.smartbusiness.dashboard.model.Product;
import java.util.List;

public interface ProductRepository
                   extends JpaRepository<Product,Long>{


// Available Stock
@Query(
"select sum(p.quantity) from Product p"
)
Integer availableStock();


// Low Stock (quantity less than 10)
@Query(
"select p from Product p where p.quantity < 10 and p.quantity > 0"
)
List<Product> lowStockProducts();


// Out Of Stock
List<Product> findByQuantity(int quantity);

// Inventory Value
@Query(
"select sum(p.price*p.quantity) from Product p"
)
Double inventoryValue();
}
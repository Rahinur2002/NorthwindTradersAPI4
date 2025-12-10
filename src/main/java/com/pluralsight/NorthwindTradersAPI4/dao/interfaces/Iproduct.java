package com.pluralsight.NorthwindTradersAPI4.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI4.models.Product;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface Iproduct {

    List<Product> getAllProduct();

    Product getProductByID(int productID);

    Product insert(Product product);
}

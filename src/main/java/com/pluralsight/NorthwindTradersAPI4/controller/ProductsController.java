package com.pluralsight.NorthwindTradersAPI4.controller;

import com.pluralsight.NorthwindTradersAPI4.dao.interfaces.Iproduct;
import com.pluralsight.NorthwindTradersAPI4.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductsController {
    private final Iproduct products;

    @Autowired
    public ProductsController(Iproduct products) {
        this.products = products;
    }

    @RequestMapping(path = "/products", method = RequestMethod.GET)
    public List<Product> getAllProduct() {
        return products.getAllProduct();
    }


    @RequestMapping(path = "/products/{productID}", method = RequestMethod.GET)
    public Product getProductById(@PathVariable int productID) {
        return products.getProductByID(productID);
    }

    @RequestMapping(path = "/products", method = RequestMethod.POST)
    public Product insert(Product product) {
        return products.insert(product);
    }
}

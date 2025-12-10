package com.pluralsight.NorthwindTradersAPI4.dao.interfaces;

import com.pluralsight.NorthwindTradersAPI4.models.Category;
import com.pluralsight.NorthwindTradersAPI4.models.Product;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface ICategory {
    List<Category> getAllCategory();

    Category getCategoryByID(int categoryID);

    Category insert(Category category);

}

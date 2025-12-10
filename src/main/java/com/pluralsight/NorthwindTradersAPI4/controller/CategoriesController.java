package com.pluralsight.NorthwindTradersAPI4.controllers;


import com.pluralsight.NorthwindTradersAPI4.dao.interfaces.ICategory;
import com.pluralsight.NorthwindTradersAPI4.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoriesController {
    private final ICategory categoryDao;

    @Autowired
    public CategoriesController(ICategory categoryDao) {
        this.categoryDao = categoryDao;
    }

    @RequestMapping(path = "/categories", method = RequestMethod.GET)
    public List<Category> getAllCategories() {
        return categoryDao.getAllCategory();
    }


    @RequestMapping(path = "/categories/{categoryId}", method = RequestMethod.GET)
    public Category getCategoryById(@PathVariable int categoryId) {
        return categoryDao.getCategoryByID(categoryId);
    }

    @RequestMapping(path = "/categories" , method = RequestMethod.POST)
    public Category insert(@RequestBody Category c) {
        return categoryDao.insert(c);
    }
}
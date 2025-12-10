package com.pluralsight.NorthwindTradersAPI4.dao.impl;

import com.pluralsight.NorthwindTradersAPI4.dao.interfaces.Iproduct;
import com.pluralsight.NorthwindTradersAPI4.models.Product;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class jdbcProductDAO implements Iproduct {

    private DataSource dataSource;

    @Override
    public List<Product> getAllProduct() {
        List<Product> transactions = new ArrayList<>();
        String getAllQuery = "SELECT * FROM products";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getAllQuery);
             ResultSet resultSet = selectStatement.executeQuery()) {
            while (resultSet.next()) {
                // Extract data from each row in the result set.
                int productid = resultSet.getInt("ProductID");
                String productName = resultSet.getString("ProductName");
                int categoryid = resultSet.getInt("CategoryID");
                double unitPrice = resultSet.getDouble("UnitPrice");
                // Create a Transaction object and add it to the list.
                transactions.add(new Product(productid, productName,categoryid, unitPrice));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Log or handle the SQL exception.
        }
        return transactions;
    }

    @Override
    public Product getProductByID(int productID) {
        // This method retrieves a specific transaction by its ID.
        Product product = null;
        String getByIdQuery = "SELECT * FROM products WHERE productID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getByIdQuery)) {
            selectStatement.setInt(1, productID); // Set the ID parameter in the query.
            try (ResultSet resultSet = selectStatement.executeQuery()) {
                if (resultSet.next()) {
                    int getProductID = resultSet.getInt("productID");
                    String productName = resultSet.getString("ProductName");
                    product = new Product(getProductID, productName);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return product;
    }

    @Override
    public Product insert(Product product) {
        String insertDataQuery = "INSERT INTO products (productName) VALUES (?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insertDataQuery, Statement.RETURN_GENERATED_KEYS)) {
            // Setting parameters for the insert query.
            insertStatement.setString(1, product.getProductName());
            int affectedRows = insertStatement.executeUpdate(); // Execute the insert query.

            if (affectedRows == 0) {
                throw new SQLException("Creating transaction failed, no rows affected.");
            }

            try (ResultSet generatedKeys = insertStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int generatedId = generatedKeys.getInt(1);
                    product.setProductId(generatedId);
                } else {
                    throw new SQLException("Creating transaction failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Log or handle the SQL exception.
        }

        return product;
    }

}


package com.pluralsight.userinterface;

import com.pluralsight.data.ProductDAO;
import com.pluralsight.models.Product;

import java.sql.SQLException;
import java.util.List;

public class UserInterface {


    public void start() throws SQLException {
        ProductDAO productDAO = new ProductDAO();

        List<Product> myProducts = productDAO.getProducts();

        myProducts.forEach(System.out::println);
    }
}

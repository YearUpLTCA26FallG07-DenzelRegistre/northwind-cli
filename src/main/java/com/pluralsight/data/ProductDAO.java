package com.pluralsight.data;

import com.pluralsight.models.Product;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {


    public List<Product> getProducts() throws SQLException {

        String sQL = """
                SELECT 
                productID,
                productName,
                unitPrice,
                unitsInStock
                FROM northwind.products;
                """;


        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");



        List<Product> products = null;
        try(Connection connection  = basicDataSource.getConnection() ){
            try(PreparedStatement statement =  connection.prepareStatement(sQL);){
                try(ResultSet resultset = statement.executeQuery();){

                    products = new ArrayList<>();

                    while(resultset.next()){
                        int productId = resultset.getInt(1);
                        String productName = resultset.getString(2);
                        double unitPrice = resultset.getDouble(3);
                        int unitInStock = resultset.getInt(4);


                        Product product = new Product(productId, productName, unitPrice,unitInStock);

                        products.add(product);

                        //  throw new SQLException();

                    }
                }
            }
        }

        return products;

    }
}

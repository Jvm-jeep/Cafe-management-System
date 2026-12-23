package com.shopping.serviceImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shopping.model.Product;
import com.shopping.service.ProductService;
import com.shopping.utils.DBUtil;

@Service
public class ProductServiceImpl implements ProductService {
    private final Connection connection;

    public ProductServiceImpl() throws ClassNotFoundException {
        connection = DBUtil.getConnection();
    }

    @Override
    public List<Product> viewAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM PRODUCT";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Product product = new Product();
                product.setProductId(results.getInt(1));
                product.setProductName(results.getString(2));
                product.setProductPrice(results.getInt(3));
                product.setProductDescription(results.getString(4));
                product.setImageUrl(results.getString(5));
                product.setCategoryId(results.getInt(6));
                products.add(product);
            }
            return products;
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to load products.", exception);
        }
    }

    @Override
    public void addProduct(Product product) {
        String sql = "INSERT INTO PRODUCT VALUES(?,?,?,?,?,?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, product.getProductId());
            statement.setString(2, product.getProductName());
            statement.setInt(3, product.getProductPrice());
            statement.setString(4, product.getProductDescription());
            statement.setString(5, product.getImageUrl());
            statement.setInt(6, product.getCategoryId());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to add product.", exception);
        }
    }

    @Override
    public void updateProduct(Product product) {
        String sql = "UPDATE PRODUCT SET productname=?,productprice=?,productdescription=?,imageurl=?,categoryid=? WHERE productid=?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getProductName());
            statement.setInt(2, product.getProductPrice());
            statement.setString(3, product.getProductDescription());
            statement.setString(4, product.getImageUrl());
            statement.setInt(5, product.getCategoryId());
            statement.setInt(6, product.getProductId());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to update product.", exception);
        }
    }

    @Override
    public void deleteProduct(int id) {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM product WHERE productid=?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to delete product.", exception);
        }
    }
}

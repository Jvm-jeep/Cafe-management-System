package com.shopping.serviceImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shopping.model.Category;
import com.shopping.service.CategoryService;
import com.shopping.utils.DBUtil;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final Connection connection;

    public CategoryServiceImpl() throws ClassNotFoundException {
        connection = DBUtil.getConnection();
    }

    @Override
    public List<Category> viewAllCategorys() {
        List<Category> categories = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement("SELECT * FROM CATEGORY");
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Category category = new Category();
                category.setCategoryId(results.getInt(1));
                category.setCategoryName(results.getString(2));
                category.setCategoryImageUrl(results.getString(3));
                categories.add(category);
            }
            return categories;
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to load categories.", exception);
        }
    }

    @Override
    public void addCategory(Category category) {
        String sql = "INSERT INTO CATEGORY VALUES(?,?,?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, category.getCategoryId());
            statement.setString(2, category.getCategoryName());
            statement.setString(3, category.getCategoryImageUrl());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to add category.", exception);
        }
    }

    @Override
    public void updateCategory(Category category) {
        String sql = "UPDATE CATEGORY SET categoryname=?,categoryimageurl=? WHERE categoryid=?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, category.getCategoryName());
            statement.setString(2, category.getCategoryImageUrl());
            statement.setInt(3, category.getCategoryId());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to update category.", exception);
        }
    }

    @Override
    public void deleteCategory(int id) {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM category WHERE categoryid=?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to delete category.", exception);
        }
    }
}

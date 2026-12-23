package com.shopping.serviceImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shopping.model.Item;
import com.shopping.service.ItemService;
import com.shopping.utils.DBUtil;

@Service
public class ItemServiceImpl implements ItemService {
    private final Connection connection;

    public ItemServiceImpl() throws ClassNotFoundException {
        connection = DBUtil.getConnection();
    }

    @Override
    public List<Item> viewAllItems() {
        List<Item> items = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement("SELECT * FROM ITEM");
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Item item = new Item();
                item.setItemId(results.getInt(1));
                item.setItemName(results.getString(2));
                item.setItemPrice(results.getInt(3));
                item.setItemDescription(results.getString(4));
                item.setImageUrl(results.getString(5));
                item.setCategory(results.getString(6));
                item.setCustomerId(results.getInt(7));
                items.add(item);
            }
            return items;
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to load items.", exception);
        }
    }

    @Override
    public void addItem(Item item) {
        String sql = "INSERT INTO CART(cartName,cartPrice,cartDescription,imageUrl,category,custId,itemId) VALUES(?,?,?,?,?,?,?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, item.getItemName());
            statement.setInt(2, item.getItemPrice());
            statement.setString(3, item.getItemDescription());
            statement.setString(4, item.getImageUrl());
            statement.setString(5, item.getCategory());
            statement.setInt(6, item.getCustomerId());
            statement.setInt(7, item.getItemId());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to add item to cart.", exception);
        }
    }
}

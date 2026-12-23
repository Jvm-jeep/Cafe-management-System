package com.shopping.serviceImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shopping.model.Cartitem;
import com.shopping.service.CartitemService;
import com.shopping.utils.DBUtil;

@Service
public class CartitemServiceImpl implements CartitemService {
    private final Connection connection;

    public CartitemServiceImpl() throws ClassNotFoundException {
        connection = DBUtil.getConnection();
    }

    @Override
    public List<Cartitem> viewAllCartitems() {
        List<Cartitem> cartItems = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement("SELECT * FROM CART");
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Cartitem cartItem = new Cartitem();
                cartItem.setCartId(results.getInt(1));
                cartItem.setCartName(results.getString(2));
                cartItem.setCartPrice(results.getFloat(3));
                cartItem.setCartDescription(results.getString(4));
                cartItem.setImageUrl(results.getString(5));
                cartItem.setCategory(results.getString(6));
                cartItem.setCustId(results.getInt(7));
                cartItem.setItemId(results.getInt(8));
                cartItems.add(cartItem);
            }
            return cartItems;
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to load cart items.", exception);
        }
    }

    @Override
    public void deleteCartitem(int id) {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM CART WHERE cartId=?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to delete cart item.", exception);
        }
    }
}

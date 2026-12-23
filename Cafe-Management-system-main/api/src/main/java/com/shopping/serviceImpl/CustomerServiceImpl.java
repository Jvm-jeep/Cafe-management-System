package com.shopping.serviceImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.shopping.model.Customer;
import com.shopping.service.CustomerService;
import com.shopping.utils.DBUtil;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final Connection connection;

    public CustomerServiceImpl() throws ClassNotFoundException {
        this.connection = DBUtil.getConnection();
    }

    @Override
    public List<Customer> viewAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM CUSTOMER";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Customer customer = new Customer();
                customer.setCustomerId(results.getInt(1));
                customer.setCustomerName(results.getString(2));
                customer.setGender(results.getString(3));
                customer.setMailId(results.getString(4));
                customer.setPhone(results.getString(5));
                customer.setAddress(results.getString(6));
                customer.setUsername(results.getString(7));
                // Never serialize stored passwords in customer-list API responses.
                customers.add(customer);
            }
            return customers;
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to load customers.", exception);
        }
    }

    @Override
    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO CUSTOMER VALUES(?,?,?,?,?,?,?,?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customer.getCustomerId());
            statement.setString(2, customer.getCustomerName());
            statement.setString(3, customer.getGender());
            statement.setString(4, customer.getMailId());
            statement.setString(5, customer.getPhone());
            statement.setString(6, customer.getAddress());
            statement.setString(7, customer.getUsername());
            statement.setString(8, customer.getPassword());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to add customer.", exception);
        }
    }

    @Override
    public void updateCustomer(Customer customer) {
        String sql = "UPDATE CUSTOMER SET customername=?,gender=?,mailid=?,phone=?,address=?,username=?,password=? WHERE customerid=?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, customer.getCustomerName());
            statement.setString(2, customer.getGender());
            statement.setString(3, customer.getMailId());
            statement.setString(4, customer.getPhone());
            statement.setString(5, customer.getAddress());
            statement.setString(6, customer.getUsername());
            statement.setString(7, customer.getPassword());
            statement.setInt(8, customer.getCustomerId());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to update customer.", exception);
        }
    }

    @Override
    public void deleteCustomer(int id) {
        String sql = "DELETE FROM customer WHERE customerid=?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to delete customer.", exception);
        }
    }

    @Override
    public int loginValidation(String username, String password) {
        // This parameterized query prevents SQL injection. Password hashing is still
        // required before this legacy plaintext-password flow can be production-ready.
        String sql = "SELECT 1 FROM CUSTOMER WHERE username=? AND password=?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            statement.setString(2, password);
            try (ResultSet results = statement.executeQuery()) {
                return results.next() ? 1 : 0;
            }
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to validate login.", exception);
        }
    }
}

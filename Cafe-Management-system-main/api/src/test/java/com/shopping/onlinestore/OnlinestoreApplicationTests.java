package com.shopping.onlinestore;

import com.shopping.service.CartitemService;
import com.shopping.service.CategoryService;
import com.shopping.service.CustomerService;
import com.shopping.service.ItemService;
import com.shopping.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
class OnlinestoreApplicationTests {
    @MockBean private CartitemService cartitemService;
    @MockBean private CategoryService categoryService;
    @MockBean private CustomerService customerService;
    @MockBean private ItemService itemService;
    @MockBean private ProductService productService;

    @Test
    void contextLoadsWithoutConnectingToAnExternalDatabase() {
    }
}

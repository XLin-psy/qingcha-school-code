package org.example.shiyan1;

import org.example.shiyan1.controller.AccountingController;
import org.example.shiyan1.entity.AccountCategory;
import org.example.shiyan1.entity.AccountRecord;
import org.example.shiyan1.service.AccountingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountingController.class)
public class AccountingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountingService accountingService;

    @Test
    public void testGetCategories() throws Exception {
        AccountCategory category = new AccountCategory();
        category.setId(1);
        category.setName("Test Category");
        List<AccountCategory> categories = Arrays.asList(category);

        when(accountingService.getAllCategories()).thenReturn(categories);

        mockMvc.perform(get("/accounting/categories"))
                .andExpect(status().isOk())
                .andExpect(view().name("categories"))
                .andExpect(model().attribute("categories", categories));
    }

    @Test
    public void testAddCategory() throws Exception {
        AccountCategory category = new AccountCategory();
        category.setName("New Category");

        mockMvc.perform(post("/accounting/categories")
                        .flashAttr("category", category))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/accounting/categories"));
    }

    // 可以按照类似方式添加其他方法的测试
}
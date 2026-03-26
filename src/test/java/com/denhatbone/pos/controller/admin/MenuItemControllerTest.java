package com.denhatbone.pos.controller.admin;

import com.denhatbone.pos.dto.menuItemDTO.UpdateMenuItemRequest;
import com.denhatbone.pos.entity.MenuItemEntity;
import com.denhatbone.pos.repository.MenuItemRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
@SpringBootTest
@org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
@Transactional
class MenuItemControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private MenuItemRepo menuItemRepo;
    @Autowired
    private ObjectMapper objectMapper;
    @Test
    void createMenuItem_shouldReturn201() throws Exception {

        String json = """
            {
              "name": "Bò né đặc biệt",
              "basePrice": 45000,
              "description": "Có trứng"
            }
        """;

        mockMvc.perform(post("/api/admin/menuItems")
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf()) // 👈 thêm dòng này
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.name").value("Bò né đặc biệt"));
    }

    @Test
    void updateMenuItem_shouldReturn200() throws Exception {

        // ====== GIVEN (tạo sẵn 1 record trong DB) ======
        MenuItemEntity entity = new MenuItemEntity();
        entity.setName("Bò né cũ");
        entity.setBasePrice(40000L);
        entity.setDisplayOrder(0);
        entity.setActive(true);
        entity.setAvailable(true);

        MenuItemEntity saved = menuItemRepo.save(entity);

        // ====== WHEN (gửi request update) ======
        UpdateMenuItemRequest request = new UpdateMenuItemRequest();
        request.setName("Bò né mới");
        request.setBasePrice(50000L);
        request.setActive(false);

        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(put("/api/admin/menuItems/{id}", saved.getId())
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bò né mới"))
                .andExpect(jsonPath("$.basePrice").value(50000))
                .andExpect(jsonPath("$.active").value(false));
    }
    @Test
    void updateMenuItem_notFound_shouldReturn404() throws Exception {

        UpdateMenuItemRequest request = new UpdateMenuItemRequest();
        request.setName("Không tồn tại");

        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(put("/api/admin/menuItems/{id}", 99999L)
                        .with(user("admin").roles("ADMIN"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print())
                .andExpect(status().isNotFound());
    }
}
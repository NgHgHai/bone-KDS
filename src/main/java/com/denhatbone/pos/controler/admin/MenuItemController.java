package com.denhatbone.pos.controler.admin;

import com.denhatbone.pos.dto.menuItemDTO.CreateMenuItemRequest;
import com.denhatbone.pos.dto.menuItemDTO.MenuItemResponse;
import com.denhatbone.pos.dto.menuItemDTO.UpdateMenuItemRequest;
import com.denhatbone.pos.exception.ResourceNotFoundException;
import com.denhatbone.pos.service.admin.MenuAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/menuItems")
public class MenuItemController {
    private final MenuAdminService menuAdminService;

    @PostMapping()
    public ResponseEntity<MenuItemResponse> createMenuItem(@Valid @RequestBody CreateMenuItemRequest request){
        MenuItemResponse response = menuAdminService.createMenuItem(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }
    @PutMapping("{id}")
    public ResponseEntity<MenuItemResponse> updateMenuItem(@PathVariable Long id,@Valid @RequestBody UpdateMenuItemRequest request) {
        MenuItemResponse response = menuAdminService.updateMenuItem(id, request);
        return ResponseEntity.ok(response);
    }

}

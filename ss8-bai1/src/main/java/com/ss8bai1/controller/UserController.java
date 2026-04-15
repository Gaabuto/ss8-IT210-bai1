package com.ss8bai1.controller;

import com.ss8bai1.model.dto.AddressDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDTO addressDto) {
        // Logic lưu database ở đây
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}

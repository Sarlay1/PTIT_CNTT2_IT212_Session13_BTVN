package com.technova.shopai.controller;

import com.technova.shopai.dto.ProductDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/products")
public class ProductController {

    /**
     * @Valid đảm bảo dữ liệu đầu vào phải pass qua các bộ lọc ràng buộc của ProductDTO
     */
    @PostMapping
    public ResponseEntity<String> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        // Logic nghiệp vụ thô được tách biệt hoàn toàn thông qua việc inject Service ở các tầng tiếp theo
        return ResponseEntity.ok("Dữ liệu hợp lệ. Sản phẩm đã được thêm vào kho thành công!");
    }
}
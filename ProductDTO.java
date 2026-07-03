package com.technova.shopai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductDTO {
    @NotBlank(message = "Tên sản phẩm không được phép để trống")
    private String name;

    @NotNull(message = "Giá tiền sản phẩm bắt buộc phải nhập")
    @Positive(message = "Giá sản phẩm phải lớn hơn 0")
    private Double price;

    private String description;
}
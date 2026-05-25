package com.example.bai1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO dùng để nhận dữ liệu từ client khi thêm sản phẩm vào giỏ hàng
 * Các validation được áp dụng để đảm bảo dữ liệu đầu vào hợp lệ
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddToCartRequestDTO {

    // Mã người dùng - bắt buộc có và không được rỗng
    @NotBlank(message = "userId không được để trống")
    private String userId;

    // Mã sản phẩm - bắt buộc có và không được rỗng
    @NotBlank(message = "productId không được để trống")
    private String productId;

    // Số lượng sản phẩm - bắt buộc có và phải lớn hơn 0
    @NotNull(message = "quantity không được để trống")
    @Min(value = 1, message = "quantity phải lớn hơn 0")
    private Integer quantity;
}


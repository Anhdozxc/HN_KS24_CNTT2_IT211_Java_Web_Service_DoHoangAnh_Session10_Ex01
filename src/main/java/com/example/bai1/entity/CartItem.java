package com.example.bai1.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Thực thể CartItem - Đại diện cho một sản phẩm trong giỏ hàng
 * id (Long): Định danh duy nhất của sản phẩm trong giỏ
 * userId (String): Mã người dùng sở hữu giỏ hàng
 * productId (String): Mã sản phẩm
 * quantity (Integer): Số lượng sản phẩm trong giỏ
 */
@Entity
@Table(name = "cart_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    // Định danh duy nhất, tự động tăng
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Mã người dùng - bắt buộc không được rỗng
    @Column(nullable = false)
    private String userId;

    // Mã sản phẩm - bắt buộc không được rỗng
    @Column(nullable = false)
    private String productId;

    // Số lượng sản phẩm - bắt buộc > 0
    @Column(nullable = false)
    private Integer quantity;
}


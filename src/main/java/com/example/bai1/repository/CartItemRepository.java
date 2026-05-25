package com.example.bai1.repository;

import com.example.bai1.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository dùng để thao tác với dữ liệu CartItem trong cơ sở dữ liệu
 * Cung cấp các phương thức CRUD cơ bản và tìm kiếm theo điều kiện
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // Tìm tất cả CartItem của một người dùng cụ thể
    List<CartItem> findByUserId(String userId);

    // Tìm CartItem của một user với một sản phẩm cụ thể
    Optional<CartItem> findByUserIdAndProductId(String userId, String productId);
}


package com.example.bai1.controller;

import com.example.bai1.dto.AddToCartRequestDTO;
import com.example.bai1.entity.CartItem;
import com.example.bai1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller xử lý các request liên quan đến giỏ hàng
 * Cung cấp 2 endpoint chính:
 * - POST /api/cart/add: Thêm sản phẩm vào giỏ hàng
 * - GET /api/cart/{userId}: Lấy danh sách sản phẩm trong giỏ
 */
@Slf4j
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartItemController {

    private final CartItemService cartItemService;

    /**
     * Endpoint thêm sản phẩm vào giỏ hàng
     * Request body: { "userId": "U01", "productId": "P123", "quantity": 2 }
     *
     * Validation được áp dụng tự động bởi @Valid
     * Nếu dữ liệu không hợp lệ, Spring sẽ trả về 400 Bad Request
     */
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addToCart(@Valid @RequestBody AddToCartRequestDTO request) {
        try {
            // Ghi log khi nhận request từ client
            log.info("Request thêm vào giỏ hàng nhận được - userId: {}, productId: {}, quantity: {}",
                     request.getUserId(), request.getProductId(), request.getQuantity());

            // Gọi service để xử lý logic thêm vào giỏ hàng
            CartItem result = cartItemService.addToCart(request);

            // Xây dựng response thành công
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Thêm sản phẩm vào giỏ hàng thành công");
            response.put("data", result);

            // Ghi log response thành công
            log.info("Thêm vào giỏ hàng thành công - cartItemId: {}", result.getId());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Ghi log lỗi nếu có exception
            log.error("Lỗi khi thêm sản phẩm vào giỏ hàng: {}", e.getMessage(), e);

            // Xây dựng response lỗi
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Lỗi khi thêm sản phẩm: " + e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Endpoint lấy danh sách sản phẩm trong giỏ hàng của một người dùng
     * URL: GET /api/cart/U01
     */
    @GetMapping("/{userId}")
    public ResponseEntity<Map<String, Object>> getCart(@PathVariable String userId) {
        try {
            // Ghi log request lấy giỏ hàng
            log.info("Request lấy giỏ hàng - userId: {}", userId);

            // Gọi service để lấy danh sách sản phẩm
            List<CartItem> cartItems = cartItemService.getCartByUserId(userId);

            // Xây dựng response
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("userId", userId);
            response.put("totalItems", cartItems.size());
            response.put("data", cartItems);

            // Ghi log lấy dữ liệu thành công
            log.info("Lấy giỏ hàng thành công - userId: {}, số lượng sản phẩm: {}", userId, cartItems.size());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Ghi log lỗi
            log.error("Lỗi khi lấy giỏ hàng của userId {}: {}", userId, e.getMessage(), e);

            // Xây dựng response lỗi
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Lỗi khi lấy giỏ hàng: " + e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Endpoint xóa toàn bộ giỏ hàng của một người dùng (tính năng bổ sung)
     * URL: DELETE /api/cart/clear/U01
     */
    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Map<String, Object>> clearCart(@PathVariable String userId) {
        try {
            // Ghi log khi xóa giỏ hàng
            log.info("Request xóa giỏ hàng - userId: {}", userId);

            // Gọi service để xóa
            cartItemService.clearCart(userId);

            // Xây dựng response
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Xóa giỏ hàng thành công");

            log.info("Xóa giỏ hàng thành công - userId: {}", userId);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Ghi log lỗi
            log.error("Lỗi khi xóa giỏ hàng của userId {}: {}", userId, e.getMessage(), e);

            // Xây dựng response lỗi
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Lỗi khi xóa giỏ hàng: " + e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}


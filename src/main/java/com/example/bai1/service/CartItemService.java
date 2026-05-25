package com.example.bai1.service;

import com.example.bai1.dto.AddToCartRequestDTO;
import com.example.bai1.entity.CartItem;
import com.example.bai1.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service xử lý logic nghiệp vụ của giỏ hàng
 * - Thêm sản phẩm vào giỏ hàng (cộng dồn nếu sản phẩm đã có hoặc tạo mới)
 * - Lấy danh sách sản phẩm của một người dùng
 * - Ghi log mọi thao tác thành công hay thất bại
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    /**
     * Thêm sản phẩm vào giỏ hàng với xử lý logic cộng dồn
     * Nếu sản phẩm đã có trong giỏ của user, cộng dồn số lượng
     * Nếu chưa có, tạo mới bản ghi
     */
    public CartItem addToCart(AddToCartRequestDTO request) {
        String userId = request.getUserId();
        String productId = request.getProductId();
        Integer quantity = request.getQuantity();

        // Ghi log thông tin request từ client
        log.info("Nhận yêu cầu thêm vào giỏ hàng - userId: {}, productId: {}, quantity: {}",
                 userId, productId, quantity);

        // Tìm xem sản phẩm này đã có trong giỏ của user chưa
        Optional<CartItem> existingItem = cartItemRepository.findByUserIdAndProductId(userId, productId);

        CartItem result;
        if (existingItem.isPresent()) {
            // Nếu sản phẩm đã tồn tại, cộng dồn số lượng
            CartItem cartItem = existingItem.get();
            Integer oldQuantity = cartItem.getQuantity();
            Integer newQuantity = oldQuantity + quantity;

            cartItem.setQuantity(newQuantity);
            result = cartItemRepository.save(cartItem);

            // Ghi log thành công khi cộng dồn
            log.info("Cộng dồn số lượng sản phẩm thành công - userId: {}, productId: {}, cũ: {}, mới: {}",
                     userId, productId, oldQuantity, newQuantity);
        } else {
            // Nếu sản phẩm chưa tồn tại, tạo mới bản ghi
            CartItem newItem = new CartItem();
            newItem.setUserId(userId);
            newItem.setProductId(productId);
            newItem.setQuantity(quantity);

            result = cartItemRepository.save(newItem);

            // Ghi log thành công khi tạo mới
            log.info("Tạo sản phẩm mới trong giỏ hàng thành công - userId: {}, productId: {}, quantity: {}",
                     userId, productId, quantity);
        }

        return result;
    }

    /**
     * Lấy danh sách tất cả sản phẩm trong giỏ hàng của một người dùng
     */
    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy giỏ hàng của người dùng - userId: {}", userId);

        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);

        // Ghi log số lượng sản phẩm tìm được
        log.info("Tìm được {} sản phẩm trong giỏ hàng của userId: {}", cartItems.size(), userId);

        return cartItems;
    }

    /**
     * Xóa tất cả sản phẩm trong giỏ hàng của một người dùng
     */
    public void clearCart(String userId) {
        log.info("Xóa toàn bộ giỏ hàng của người dùng - userId: {}", userId);

        List<CartItem> items = cartItemRepository.findByUserId(userId);
        cartItemRepository.deleteAll(items);

        log.info("Đã xóa {} sản phẩm khỏi giỏ hàng của userId: {}", items.size(), userId);
    }
}


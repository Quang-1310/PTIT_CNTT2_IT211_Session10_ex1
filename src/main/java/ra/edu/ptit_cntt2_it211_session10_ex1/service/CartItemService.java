package ra.edu.ptit_cntt2_it211_session10_ex1.service;

import ra.edu.ptit_cntt2_it211_session10_ex1.model.dto.request.CartItemDTO;
import ra.edu.ptit_cntt2_it211_session10_ex1.model.entity.CartItem;

import java.util.List;

public interface CartItemService {
    List<CartItem> getCartItems();
    CartItem insertCartItem(CartItemDTO cartItemDTO);
    CartItem updateCartItem(CartItemDTO cartItemDTO, Long cartItemId);
    void deleteCartItem(Long cartItemId);
    List<CartItem> getCartItemByUserId(String userID);
}

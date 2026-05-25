package ra.edu.ptit_cntt2_it211_session10_ex1.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session10_ex1.model.dto.request.CartItemDTO;
import ra.edu.ptit_cntt2_it211_session10_ex1.model.entity.CartItem;
import ra.edu.ptit_cntt2_it211_session10_ex1.repository.CartItemRepository;
import ra.edu.ptit_cntt2_it211_session10_ex1.service.CartItemService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository cartItemRepository;

    @Override
    public List<CartItem> getCartItems() {
        return cartItemRepository.findAll();
    }

    @Override
    public CartItem insertCartItem(CartItemDTO cartItemDTO) {
        if (cartItemDTO.getQuantity() <= 0) {
            log.error("Xử lý thất bại: Số lượng thêm mới phải lớn hơn 0. Số lượng gửi lên: {}", cartItemDTO.getQuantity());
            throw new IllegalArgumentException("Thêm mới sản phẩm thất bại. Số lượng sản phẩm phải > 0");
        }

        Optional<CartItem> existingCartItem = cartItemRepository.findByUserIdAndProductId(cartItemDTO.getUserId(), cartItemDTO.getProductId());

        if (existingCartItem.isPresent()) {
            CartItem itemInDb = existingCartItem.get();
            int oldQuantity = itemInDb.getQuantity();
            int newQuantity = oldQuantity + cartItemDTO.getQuantity();

            log.info("Phát hiện sản phẩm trùng lặp trong giỏ hàng (UserId: {}, ProductId: {}). " +
                            "Bắt đầu thực hiện cộng dồn: {} (Cũ) + {} (Thêm mới) = {} (Tổng mới)",
                    cartItemDTO.getUserId(), cartItemDTO.getProductId(), oldQuantity, cartItemDTO.getQuantity(), newQuantity);

            itemInDb.setQuantity(newQuantity);
            return cartItemRepository.save(itemInDb);
        }

        log.info("Sản phẩm chưa tồn tại trong giỏ hàng. Tiến hành tạo mới bản ghi cho ProductId: {} và UserId: {}",
                cartItemDTO.getProductId(), cartItemDTO.getUserId());

        CartItem newCartItem = new CartItem();
        newCartItem.setUserId(cartItemDTO.getUserId());
        newCartItem.setProductId(cartItemDTO.getProductId());
        newCartItem.setQuantity(cartItemDTO.getQuantity());

        return cartItemRepository.save(newCartItem);
    }

    @Override
    public CartItem updateCartItem(CartItemDTO cartItemDTO, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId).orElseThrow(() ->{
            log.error("Xử lý thất bại: Không tìm thấy CartItem với ID: {}", cartItemId);
            return new NoSuchElementException("Không tìm thấy sản phẩm");
        });

        if(cartItemDTO.getQuantity() < 0){
            log.error("Xử lý thất bại: Số lượng cập nhật phải lớn hơn 0. Số lượng gửi lên: {}", cartItemDTO.getQuantity());
            throw new IllegalArgumentException("Số lượng sản phẩm phải > 0");
        }
        log.info("Tiến hành cập nhật thông tin CartItem ID: {}. Số lượng cũ: {}, Số lượng mới: {}",
                cartItemId, cartItem.getQuantity(), cartItemDTO.getQuantity());
        cartItem.setUserId(cartItemDTO.getUserId());
        cartItem.setProductId(cartItemDTO.getProductId());
        cartItem.setQuantity(cartItemDTO.getQuantity());
        return cartItemRepository.save(cartItem);
    }

    @Override
    public void deleteCartItem(Long cartItemId) {
        cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> {
                    log.error("Xóa thất bại: Không tìm thấy CartItem với ID: {}", cartItemId);
                    return new NoSuchElementException("Không tìm thấy sản phẩm để xóa");
                });
        cartItemRepository.deleteById(cartItemId);
    }

    @Override
    public List<CartItem> getCartItemByUserId(String userID) {
        return cartItemRepository.findByUserId(userID);
    }
}

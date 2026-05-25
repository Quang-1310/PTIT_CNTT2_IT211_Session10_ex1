package ra.edu.ptit_cntt2_it211_session10_ex1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session10_ex1.model.dto.request.CartItemDTO;
import ra.edu.ptit_cntt2_it211_session10_ex1.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session10_ex1.model.entity.CartItem;
import ra.edu.ptit_cntt2_it211_session10_ex1.service.CartItemService;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cartItems")
@Slf4j
public class CartItemController {

    private final CartItemService cartItemService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<CartItem>>> getCartItems(){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sản phẩm trong giỏ hàng thành công",
                cartItemService.getCartItems(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<ApiDataResponse<CartItem>> insertCartItem(@Valid @RequestBody CartItemDTO cartItemDTO){
        log.info("Nhận request thêm sản phẩm vào giỏ hàng. UserId: {}, ProductId: {}, Quantity: {}",
                cartItemDTO.getUserId(), cartItemDTO.getProductId(), cartItemDTO.getQuantity());

        try{
            log.info("Thêm sản phẩm vào giỏ hàng thành công cho UserId: {}, ProductId: {}",
                    cartItemDTO.getUserId(), cartItemDTO.getProductId());

            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Thêm mới sản phẩm vào giỏ hàng thành công",
                    cartItemService.insertCartItem(cartItemDTO),
                    HttpStatus.CREATED
            ), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            log.error("Thêm sản phẩm vào giỏ hàng THẤT BẠI cho UserId: {}. Lý do: {}",
                    cartItemDTO.getUserId(), e.getMessage());
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Thêm mới sản phẩm thất bại. Số lượng sản phẩm phải > 0",
                    null,
                    HttpStatus.BAD_REQUEST
            ), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{cartItemId}")
    public ResponseEntity<ApiDataResponse<CartItem>> updateCartItem(@RequestBody CartItemDTO cartItemDTO, @PathVariable Long cartItemId){
        log.info("Nhận request cập nhật CartItem ID: {}", cartItemId);
        try {
            CartItem updated = cartItemService.updateCartItem(cartItemDTO, cartItemId);
            log.info("Cập nhật CartItem ID: {} THÀNH CÔNG.", cartItemId);
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật sản phẩm trong giỏ hàng thành công",
                    updated,
                    HttpStatus.OK
            ), HttpStatus.OK);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            log.error("Cập nhật CartItem ID: {} THẤT BẠI. Lý do: {}", cartItemId, e.getMessage());
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.BAD_REQUEST
            ), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{cartItemId}")
    public void updateCartItem(@PathVariable Long cartItemId){
            cartItemService.deleteCartItem(cartItemId);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiDataResponse<List<CartItem>>> getCartItemByUserId(@PathVariable String userId){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sản phẩm theo người dùng thành công",
                cartItemService.getCartItemByUserId(userId),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}

package com.team2.shopee_api.controller;

import com.team2.shopee_api.dto.request.CartItemRequestDto;
import com.team2.shopee_api.dto.request.UpdateCartItemRequestDto;
import com.team2.shopee_api.dto.response.CartItemResponseDto;
import com.team2.shopee_api.dto.response.CartResponseDto;
import com.team2.shopee_api.dto.response.ResponseSuccess;
import com.team2.shopee_api.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/cart")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:3000")
public class CartController {

    public final CartService cartService;

    @GetMapping("/{cart-id}")
    public ResponseSuccess<CartResponseDto> getCartItems(@PathVariable(value = "cart-id") Long cartId) {

        return new ResponseSuccess<>(HttpStatus.OK.value(), "Get cart successfully", cartService.getCart(cartId));
    }


    @GetMapping("/{cart-id}/quantity-cart-item")
    public ResponseSuccess<Long> countCartItem(@PathVariable(value = "cart-id") Long cartId) {

        return new ResponseSuccess<>(HttpStatus.OK.value(), "Count cart item successfully", cartService.countCartItem(cartId));
    }

    @PostMapping("/")
    public ResponseSuccess<Long> addCartItems(@RequestBody CartItemRequestDto cartItemRequestDto) {
        return new ResponseSuccess<>(HttpStatus.OK.value(), "Add cart item successfully", cartService.addCartItems(cartItemRequestDto));

    }


    @PutMapping("/")
    public ResponseSuccess<CartItemResponseDto> updateCartItem(@RequestBody UpdateCartItemRequestDto updateCartItemRequestDto) {
        return new ResponseSuccess<>(HttpStatus.OK.value(), "Update cart item successfully", cartService.updateCartItem(updateCartItemRequestDto));
    }

    @DeleteMapping("/{cart-item-id}")
    public ResponseSuccess<CartItemResponseDto> deleteCartItem(@PathVariable("cart-item-id") Long cartItemId) {
        cartService.delCartItem(cartItemId);
        return new ResponseSuccess<>(HttpStatus.NO_CONTENT.value(), "delete cart item successfully");
    }


}

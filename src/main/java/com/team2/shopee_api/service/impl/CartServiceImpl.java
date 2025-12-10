package com.team2.shopee_api.service.impl;

import com.team2.shopee_api.converter.CartConverter;
import com.team2.shopee_api.converter.CartItemConverter;
import com.team2.shopee_api.dto.request.CartItemRequestDto;
import com.team2.shopee_api.dto.request.UpdateCartItemRequestDto;
import com.team2.shopee_api.dto.response.CartItemResponseDto;
import com.team2.shopee_api.dto.response.CartResponseDto;
import com.team2.shopee_api.entity.CartEntity;
import com.team2.shopee_api.entity.CartItemEntity;
import com.team2.shopee_api.entity.ProductEntity;
import com.team2.shopee_api.entity.VariantEntity;
import com.team2.shopee_api.exception.ResourceNotFoundException;
import com.team2.shopee_api.repository.CartItemRepository;
import com.team2.shopee_api.repository.CartRepository;
import com.team2.shopee_api.repository.ProductRepository;
import com.team2.shopee_api.repository.VariantRepository;
import com.team2.shopee_api.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartConverter cartConverter;

    private final CartItemConverter cartItemConverter;

    private final CartItemRepository cartItemRepository;

    private final CartRepository cartRepository;

    private final ProductRepository productRepository;

    private final VariantRepository variantRepository;

    @Override
    public CartResponseDto getCart(Long cartId) {

        CartEntity cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not available"));

        return cartConverter.entityToDto(cart);
    }

    @Override
    @Transactional
    public Long addCartItems(CartItemRequestDto cartItemRequestDto) {

        ProductEntity productEntity = productRepository.findById(cartItemRequestDto.getProductId())

                .orElseThrow(() -> new ResourceNotFoundException("Not found product"));

        VariantEntity variantEntity = variantRepository.findById(cartItemRequestDto.getVariantId())
                .orElseThrow(() -> new ResourceNotFoundException("Not found variant"));

        CartEntity cartEntity = cartRepository.findById(cartItemRequestDto.getCartId())
                .orElseThrow(() -> new ResourceNotFoundException("Not found cart"));

        CartItemEntity cartItemEntity = cartItemConverter.dtoToEntity(cartItemRequestDto);
        cartItemEntity.setAmount(cartItemEntity.getQuantity() * cartItemEntity.getUnitPrice());

        productEntity.saveCartItem(cartItemEntity);

        variantEntity.saveCartItem(cartItemEntity);

        cartEntity.saveCartItem(cartItemEntity);

        cartItemRepository.save(cartItemEntity);

        return null;
    }

    @Override
    public CartItemResponseDto updateCartItem(UpdateCartItemRequestDto updateCartItemRequestDto) {
        CartItemEntity cartItemEntity = cartItemRepository.findById(updateCartItemRequestDto.getCartItemId())

                .orElseThrow(() -> new ResourceNotFoundException("Not found cart item"));
        if (updateCartItemRequestDto.getQuantity() != null) {
            cartItemEntity.setQuantity(updateCartItemRequestDto.getQuantity());
            cartItemEntity.setAmount(cartItemEntity.getQuantity() * cartItemEntity.getUnitPrice());
        }

        if (updateCartItemRequestDto.getVariantId() != null) {
            VariantEntity variantEntity = cartItemEntity.getVariant();
            variantEntity.removeCartItem(cartItemEntity);
            VariantEntity newVariant = variantRepository.findById(updateCartItemRequestDto.getVariantId())

                    .orElseThrow(() -> new ResourceNotFoundException("Not found variant"));
            newVariant.saveCartItem(cartItemEntity);
            cartItemEntity.setVariant(newVariant);
        }

        return cartItemConverter.entityToDto(cartItemRepository.save(cartItemEntity));
    }

    @Override
    public Long countCartItem(Long cartId) {
        return cartItemRepository.countByCartId(cartId);
    }

    @Override
    public void delCartItem(Long cartItemId) {
        CartItemEntity cartItemEntity = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Not found cart item"));
        cartItemEntity.setCart(null);
        cartItemRepository.save(cartItemEntity);
    }
}

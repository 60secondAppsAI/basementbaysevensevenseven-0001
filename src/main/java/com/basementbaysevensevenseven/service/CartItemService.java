package com.basementbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.basementbaysevensevenseven.domain.CartItem;
import com.basementbaysevensevenseven.dto.CartItemDTO;
import com.basementbaysevensevenseven.dto.CartItemSearchDTO;
import com.basementbaysevensevenseven.dto.CartItemPageDTO;
import com.basementbaysevensevenseven.dto.CartItemConvertCriteriaDTO;
import com.basementbaysevensevenseven.service.GenericService;
import com.basementbaysevensevenseven.dto.common.RequestDTO;
import com.basementbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CartItemService extends GenericService<CartItem, Integer> {

	List<CartItem> findAll();

	ResultDTO addCartItem(CartItemDTO cartItemDTO, RequestDTO requestDTO);

	ResultDTO updateCartItem(CartItemDTO cartItemDTO, RequestDTO requestDTO);

    Page<CartItem> getAllCartItems(Pageable pageable);

    Page<CartItem> getAllCartItems(Specification<CartItem> spec, Pageable pageable);

	ResponseEntity<CartItemPageDTO> getCartItems(CartItemSearchDTO cartItemSearchDTO);
	
	List<CartItemDTO> convertCartItemsToCartItemDTOs(List<CartItem> cartItems, CartItemConvertCriteriaDTO convertCriteria);

	CartItemDTO getCartItemDTOById(Integer cartItemId);







}






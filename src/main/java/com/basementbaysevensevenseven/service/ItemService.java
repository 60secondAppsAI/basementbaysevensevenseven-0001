package com.basementbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.basementbaysevensevenseven.domain.Item;
import com.basementbaysevensevenseven.dto.ItemDTO;
import com.basementbaysevensevenseven.dto.ItemSearchDTO;
import com.basementbaysevensevenseven.dto.ItemPageDTO;
import com.basementbaysevensevenseven.dto.ItemConvertCriteriaDTO;
import com.basementbaysevensevenseven.service.GenericService;
import com.basementbaysevensevenseven.dto.common.RequestDTO;
import com.basementbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ItemService extends GenericService<Item, Integer> {

	List<Item> findAll();

	ResultDTO addItem(ItemDTO itemDTO, RequestDTO requestDTO);

	ResultDTO updateItem(ItemDTO itemDTO, RequestDTO requestDTO);

    Page<Item> getAllItems(Pageable pageable);

    Page<Item> getAllItems(Specification<Item> spec, Pageable pageable);

	ResponseEntity<ItemPageDTO> getItems(ItemSearchDTO itemSearchDTO);
	
	List<ItemDTO> convertItemsToItemDTOs(List<Item> items, ItemConvertCriteriaDTO convertCriteria);

	ItemDTO getItemDTOById(Integer itemId);







}






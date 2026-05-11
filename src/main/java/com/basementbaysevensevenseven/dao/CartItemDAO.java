package com.basementbaysevensevenseven.dao;

import java.util.List;

import com.basementbaysevensevenseven.dao.GenericDAO;
import com.basementbaysevensevenseven.domain.CartItem;





public interface CartItemDAO extends GenericDAO<CartItem, Integer> {
  
	List<CartItem> findAll();
	






}



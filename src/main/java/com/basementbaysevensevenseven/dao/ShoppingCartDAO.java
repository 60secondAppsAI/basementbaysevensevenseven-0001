package com.basementbaysevensevenseven.dao;

import java.util.List;

import com.basementbaysevensevenseven.dao.GenericDAO;
import com.basementbaysevensevenseven.domain.ShoppingCart;





public interface ShoppingCartDAO extends GenericDAO<ShoppingCart, Integer> {
  
	List<ShoppingCart> findAll();
	






}



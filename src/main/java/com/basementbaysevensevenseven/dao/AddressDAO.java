package com.basementbaysevensevenseven.dao;

import java.util.List;

import com.basementbaysevensevenseven.dao.GenericDAO;
import com.basementbaysevensevenseven.domain.Address;





public interface AddressDAO extends GenericDAO<Address, Integer> {
  
	List<Address> findAll();
	






}



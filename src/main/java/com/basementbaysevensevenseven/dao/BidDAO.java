package com.basementbaysevensevenseven.dao;

import java.util.List;

import com.basementbaysevensevenseven.dao.GenericDAO;
import com.basementbaysevensevenseven.domain.Bid;





public interface BidDAO extends GenericDAO<Bid, Integer> {
  
	List<Bid> findAll();
	






}



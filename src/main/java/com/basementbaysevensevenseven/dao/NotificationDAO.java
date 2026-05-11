package com.basementbaysevensevenseven.dao;

import java.util.List;

import com.basementbaysevensevenseven.dao.GenericDAO;
import com.basementbaysevensevenseven.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}



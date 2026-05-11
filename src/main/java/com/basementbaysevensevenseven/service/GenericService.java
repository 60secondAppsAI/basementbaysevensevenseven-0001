package com.basementbaysevensevenseven.service;

import com.basementbaysevensevenseven.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}
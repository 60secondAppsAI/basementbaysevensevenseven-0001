package com.basementbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.basementbaysevensevenseven.domain.SupportTicket;
import com.basementbaysevensevenseven.dto.SupportTicketDTO;
import com.basementbaysevensevenseven.dto.SupportTicketSearchDTO;
import com.basementbaysevensevenseven.dto.SupportTicketPageDTO;
import com.basementbaysevensevenseven.dto.SupportTicketConvertCriteriaDTO;
import com.basementbaysevensevenseven.service.GenericService;
import com.basementbaysevensevenseven.dto.common.RequestDTO;
import com.basementbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SupportTicketService extends GenericService<SupportTicket, Integer> {

	List<SupportTicket> findAll();

	ResultDTO addSupportTicket(SupportTicketDTO supportTicketDTO, RequestDTO requestDTO);

	ResultDTO updateSupportTicket(SupportTicketDTO supportTicketDTO, RequestDTO requestDTO);

    Page<SupportTicket> getAllSupportTickets(Pageable pageable);

    Page<SupportTicket> getAllSupportTickets(Specification<SupportTicket> spec, Pageable pageable);

	ResponseEntity<SupportTicketPageDTO> getSupportTickets(SupportTicketSearchDTO supportTicketSearchDTO);
	
	List<SupportTicketDTO> convertSupportTicketsToSupportTicketDTOs(List<SupportTicket> supportTickets, SupportTicketConvertCriteriaDTO convertCriteria);

	SupportTicketDTO getSupportTicketDTOById(Integer supportTicketId);







}






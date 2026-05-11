package com.basementbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.basementbaysevensevenseven.domain.Bid;
import com.basementbaysevensevenseven.dto.BidDTO;
import com.basementbaysevensevenseven.dto.BidSearchDTO;
import com.basementbaysevensevenseven.dto.BidPageDTO;
import com.basementbaysevensevenseven.dto.BidConvertCriteriaDTO;
import com.basementbaysevensevenseven.service.GenericService;
import com.basementbaysevensevenseven.dto.common.RequestDTO;
import com.basementbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BidService extends GenericService<Bid, Integer> {

	List<Bid> findAll();

	ResultDTO addBid(BidDTO bidDTO, RequestDTO requestDTO);

	ResultDTO updateBid(BidDTO bidDTO, RequestDTO requestDTO);

    Page<Bid> getAllBids(Pageable pageable);

    Page<Bid> getAllBids(Specification<Bid> spec, Pageable pageable);

	ResponseEntity<BidPageDTO> getBids(BidSearchDTO bidSearchDTO);
	
	List<BidDTO> convertBidsToBidDTOs(List<Bid> bids, BidConvertCriteriaDTO convertCriteria);

	BidDTO getBidDTOById(Integer bidId);







}






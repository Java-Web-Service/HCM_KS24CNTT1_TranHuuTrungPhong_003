package com.watchmanager.service.impl;

import com.watchmanager.dto.request.WatchRequestDTO;
import com.watchmanager.dto.response.WatchResponseDTO;
import com.watchmanager.model.entity.Watch;
import com.watchmanager.repository.WatchRepository;
import com.watchmanager.service.WatchService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;

@Service
public class WatchServiceImpl implements WatchService {

    private final WatchRepository watchRepository;

    public WatchServiceImpl(WatchRepository watchRepository) {
        this.watchRepository = watchRepository;
    }

    private WatchResponseDTO maptoDto(Watch watch) {
        WatchResponseDTO dto = new WatchResponseDTO();
        dto.setId(watch.getId());
        dto.setModelName(watch.getModelName());
        dto.setBrand(watch.getBrand());
        dto.setMovementType(watch.getMovementType());
        dto.setWatchStatus(watch.getStatus());
        return dto;
    }

    @Override
    public WatchResponseDTO createWatch(WatchRequestDTO requestDto) {
        return null;
    }

    @Override
    public WatchResponseDTO mapToDTO(Watch watch) {
        WatchResponseDTO dto = new WatchResponseDTO();
        dto.setId(watch.getId());
        dto.setModelName(watch.getModelName());
        dto.setBrand(watch.getBrand());
        dto.setMovementType(watch.getMovementType());
        dto.setWatchStatus(watch.getStatus());
        return dto;
    }

    @Override
    public Page<WatchResponseDTO> getWatches (String keyword, int page, int size) {
        Pageable pageable = (Pageable) PageRequest.of(page, size);
        Page<Watch> watches = watchRepository.searchWatches(keyword, pageable);
        return watches.map(this::maptoDto);
    }

    @Override
    public WatchResponseDTO updateWatch(Long id, WatchRequestDTO requestDto) {
        Watch watch = watchRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Cannot find watch with id:"  + id));
        watch.setModelName(dto.getModelName());
        watch.setBrand(dto.getBrand());
        watch.setPrice(dto.getprice());
        watch.setMovementType(dto.getMovementType());
        watch.setStatus(dto.getStatus());
        return mapToDTO(watchRepository.save(watch));
    }

    @Override
    public WatchResponseDTO patchWatch(Long id, WatchRequestDTO requestDto) {
        Watch watch = watchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cannot find watch with id:" + id));
        if (requestDto.getModelName() != null) {
            watch.setModelName(requestDto.getModelName());
        }
        if (requestDto.getBrand() != null) {
            watch.setBrand(requestDto.getBrand());
        }
        if (requestDto.getPrice() != null) {
            watch.setPrice(requestDto.getPrice());
        }
        if (requestDto.getMovementType() != null) {
            watch.setMovementType(requestDto.getMovementType());
        }
        if (requestDto.getStatus() != null) {
            watch.setStatus(requestDto.getStatus());
        }
        return mapToDTO(watchRepository.save(watch));
    }

    @Override
    public void deleteWatch(Long id) {
        Watch watch = watchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cannot find watch with id:" + id));
        watch.setIsDeleted(true);
        watchRepository.save(watch);

    }
}

package com.watchmanager.service;

import com.watchmanager.dto.request.WatchRequestDTO;
import com.watchmanager.dto.response.WatchResponseDTO;
import com.watchmanager.model.entity.Watch;
import org.springframework.data.domain.Page;

public interface WatchService {
    WatchResponseDTO createWatch(WatchRequestDTO requestDto);

    WatchResponseDTO mapToDTO (Watch watch);

    Page<WatchResponseDTO> getWatches(String keyword, int page, int size);
    WatchResponseDTO updateWatch(Long id, WatchRequestDTO requestDto);
    WatchResponseDTO patchWatch(Long id, WatchRequestDTO requestDto);
    void deleteWatch(Long id);
}

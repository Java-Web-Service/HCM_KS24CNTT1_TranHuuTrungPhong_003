package com.watchmanager.dto.response;

import com.watchmanager.model.enums.MovementType;
import com.watchmanager.model.enums.WatchStatus;
import lombok.Data;

@Data
public class WatchResponseDTO {
    private Long id;
    private String modelName;
    private String brand;
    private Double price;
    private MovementType movementType;
    private WatchStatus watchStatus;
}


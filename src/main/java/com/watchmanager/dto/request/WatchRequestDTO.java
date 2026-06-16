package com.watchmanager.dto.request;

import com.watchmanager.model.enums.MovementType;
import com.watchmanager.model.enums.WatchStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class WatchRequestDTO {
    @NotBlank(message = "Model name cannot be blank")
    private String modelName;

    @NotBlank(message = "Brand cannot be blank")
    private String brand;

    @Positive(message = "Price must be higher than 0")
    private  Double price;

    private MovementType movementType;
    private WatchStatus watchStatus;
}

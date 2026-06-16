package com.watchmanager.model.entity;

import com.watchmanager.model.enums.MovementType;
import com.watchmanager.model.enums.WatchStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLRestriction;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name = "watches")
@SQLRestriction("is_deleted = false")
public class Watch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "model_name")
    private String modelName;

    private String brand;

    private Double price;

    @Enumerated(EnumType.STRING)
    @Column(name =  "movement_type")
    private MovementType movementType;

    @Enumerated(EnumType.STRING)
    private WatchStatus status;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;
}

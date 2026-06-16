package com.watchmanager.repository;

import com.watchmanager.model.entity.Watch;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.awt.print.Pageable;

public interface WatchRepository extends JpaRepository<Watch, Long> {
    @Query("SELECT w FROM Watch w WHERE " +
            "(:keyword IS NULL OR LOWER(w.modelName) LIKE LOWER(CONCAT('%', :keyword, '%'))) OR " +
            "(:keyword IS NULL OR LOWER(w.brand) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Watch> searchWatches(@Param("keyword")String keyword, Pageable pageable);
}

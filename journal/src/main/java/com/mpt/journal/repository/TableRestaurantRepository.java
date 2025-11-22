package com.mpt.journal.repository;

import com.mpt.journal.entity.TableRestaurantEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


public interface TableRestaurantRepository extends JpaRepository<TableRestaurantEntity, Integer> {

    Page<TableRestaurantEntity> findAllByDeletedFalse(Pageable pageable);

    // только активные
    @Query("""
        SELECT t FROM TableRestaurantEntity t
        WHERE t.deleted = false
        AND (LOWER(t.tableNumber) LIKE LOWER(CONCAT('%', :keyword, '%')))
    """)
    Page<TableRestaurantEntity> searchActive(@Param("keyword") String keyword, Pageable pageable);

    // включая удалённые
    @Query("""
        SELECT t FROM TableRestaurantEntity t
        WHERE (LOWER(t.tableNumber) LIKE LOWER(CONCAT('%', :keyword, '%')))
    """)
    Page<TableRestaurantEntity> searchIncludingDeleted(@Param("keyword") String keyword, Pageable pageable);

}

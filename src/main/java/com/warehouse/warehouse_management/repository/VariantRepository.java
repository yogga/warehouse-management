package com.warehouse.warehouse_management.repository;

import com.warehouse.warehouse_management.model.Variant;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import jakarta.persistence.LockModeType;
import java.util.*;

@Repository
public interface VariantRepository extends JpaRepository<Variant, Long>{
    List<Variant> findByItemId(Long itemId);
    boolean existsBySku(String sku);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT v FROM Variant v WHERE v.id = :id")
    Optional<Variant> findByIdWithLock(Long id);


}

package com.my.pharmacy_back.repository;

import com.my.pharmacy_back.entity.PharmacyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PharmacyRepository extends JpaRepository<PharmacyEntity, Long> {
    // 쿼리 메서드(placeId가 중복됐는지 확인)
    boolean existsByPlaceId(String placeId);
}

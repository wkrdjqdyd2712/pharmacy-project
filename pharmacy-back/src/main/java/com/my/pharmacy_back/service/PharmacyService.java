package com.my.pharmacy_back.service;

import com.my.pharmacy_back.dto.DocumentDto;
import com.my.pharmacy_back.repository.PharmacyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PharmacyService {
    private final PharmacyRepository pharmacyRepository;
    // DocumentList 를 받아서 DB에 저장
    public void saveAll(List<DocumentDto> documentList) {
        for(DocumentDto dto: documentList){
            boolean exists = pharmacyRepository
                    .existsByPlaceId(dto.getPlaceId());
            if(exists) continue;
            // 저장
            pharmacyRepository.save(DocumentDto.toEntity(dto));
        }
    }
}

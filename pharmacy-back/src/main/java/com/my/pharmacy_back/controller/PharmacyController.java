package com.my.pharmacy_back.controller;

import com.my.pharmacy_back.dto.DocumentDto;
import com.my.pharmacy_back.dto.InputDto;
import com.my.pharmacy_back.dto.KakaoApiResponseDto;
import com.my.pharmacy_back.dto.OutputDto;
import com.my.pharmacy_back.service.KakaoAddressSearchService;
import com.my.pharmacy_back.service.KakaoCategorySearchService;
import com.my.pharmacy_back.service.PharmacyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@Slf4j
public class PharmacyController {
    private final KakaoAddressSearchService kakaoAddressSearchService;
    private final KakaoCategorySearchService kakaoCategorySearchService;
    private final PharmacyService pharmacyService;

    // ssr : Server Side Rendering
    @GetMapping("/ssr")
    public String mainForm() {
        log.trace("트레이스 로그");
        log.debug("디버그 로그");
        log.info("인포 로그");
        log.warn("워닝 로그");
        log.error("에러 로그");
        return "main";
    }

    @PostMapping("/search")
    public String searchAddress(InputDto dto, Model model) {
        log.info("입력 한 주소 : {}", dto.getAddress());
        // 1. 주소 검색 API 호출
        KakaoApiResponseDto addressResult =  kakaoAddressSearchService.requestAddressSearch(dto.getAddress());
        // 2. 주소를 입력하지 않았거나(null), 검색 실패했을 경우(비어서 온다.)
        if(addressResult == null || addressResult.getDocumentList().isEmpty()){
            log.warn("주소 검색 결과가 없습니다");
            return "main";
        }
        // 3. 첫번째 결과에서 위경도 추출
        DocumentDto documentDto = addressResult.getDocumentList().get(0);
        // 위도
        double latitude = documentDto.getLatitude();
        double longitude = documentDto.getLongitude();
        log.info("위도(y) : {}, 경도(x) : {}", latitude, longitude);
        // 4. 카테고리 검색 호출
        int radius = 1000;
        KakaoApiResponseDto result = kakaoCategorySearchService
                .resultCategorySearch(latitude, longitude, radius);
        // 출력
        for(DocumentDto pharmacy : result.getDocumentList()){
            log.info("약국명 : {}, 거리 : {}, 전화번호 : {}",
                    pharmacy.getPlaceName(), pharmacy.getDistance(), pharmacy.getPhone());
        }
        // 얻어온 전체 리스트 저장
        if ( ! result.getDocumentList().isEmpty()){
            pharmacyService.saveAll(result.getDocumentList());
        }

        // 출력용 Dto로 변환하기 - result 중 3개만...
        List<OutputDto> outputDtoList = kakaoCategorySearchService
                .makeOutputDto(result.getDocumentList());
        // output.html 에 보내기
        model.addAttribute("outputList", outputDtoList);
        return "output";
    }
}

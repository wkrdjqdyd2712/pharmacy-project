package com.my.pharmacy_back.service;

import com.my.pharmacy_back.dto.DocumentDto;
import com.my.pharmacy_back.dto.KakaoApiResponseDto;
import com.my.pharmacy_back.dto.OutputDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class KakaoCategorySearchService {
    private final RestClient restClient;
    // 카카오 RestApiKey 환경변수에서 가져오기
    @Value("${kakao.rest.api.key}")
    private String kakaoRestApiKey;
    // 위경도 찾기 url
    private static final String KAKAO_CATEGORY_URL = "https://dapi.kakao.com/v2/local/search/category";

    public KakaoApiResponseDto resultCategorySearch(
            double latitude, double longitude, double radius
    ){
        // PM9 = 약국, sort=distance = 가까운 순 정렬
        String url = KAKAO_CATEGORY_URL
                + "?category_group_code=PM9"
                + "&x={x}&y={y}&radius={radius}"
                + "&sort=distance";
        // map으로 매개변수 전달
        Map<String, Object> params = new HashMap<>();
        params.put("x", longitude);
        params.put("y", latitude);
        params.put("radius", radius);
        KakaoApiResponseDto response = restClient.get()
                .uri(url, params)
                .header(HttpHeaders.AUTHORIZATION, "KakaoAK " + kakaoRestApiKey)
                .retrieve()
                .body(KakaoApiResponseDto.class);   // JSON -> DTO 변환
        return response;
    }

    public List<OutputDto> makeOutputDto(List<DocumentDto> documentList) {
        return documentList.stream()
                .limit(3)
                .map(x -> convertDto(x))
                .toList();
    }

    // DocumentDto -> OutputDto 변환
    // 길찾기, 로드뷰 url 생성
    private OutputDto convertDto(DocumentDto documentDto) {
        String ROAD_VIEW_URL = "https://map.kakao.com/link/roadview/";
        String DIRECTION_URL = "https://map.kakao.com/link/map/";
        // 길안내 url 만들기
        // https://map.kakao.com/link/map/뜰,37.27711224365106,127.02773555464407
        String params = String.join(","
                , documentDto.getPlaceName()
                , String.valueOf(documentDto.getLatitude())
                , String.valueOf(documentDto.getLongitude()));
        String mapUrl = UriComponentsBuilder
                .fromUriString(DIRECTION_URL + params)
                .toUriString();
        // https://map.kakao.com/link/roadview/37.27711224365106,127.02773555464407
        String roadUrl = ROAD_VIEW_URL + documentDto.getLatitude() + "," +
                documentDto.getLongitude();
        // 빌더를 통해서 결합한 후 리턴
        return OutputDto.builder()
                .placeName(documentDto.getPlaceName())
                .addressName(documentDto.getAddressName())
                .phone(documentDto.getPhone())
                .distance(Double.parseDouble(String.format("%.0f m", documentDto.getDistance())))
                .directionURL(mapUrl)
                .loadViewURL(roadUrl)
                .build();
    }
}

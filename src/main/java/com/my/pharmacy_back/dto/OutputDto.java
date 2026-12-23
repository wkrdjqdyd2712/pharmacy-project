package com.my.pharmacy_back.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder  // 인스턴스 생성을 좀 더 편하게 해 주는 애
public class OutputDto {
    private String placeName;
    private String addressName;
    private String phone;
    private double longitude;
    private double latitude;
    private String distance;
    // 길안내 url
    private String directionURL;
    // 로드뷰 url
    private String loadViewURL;
}

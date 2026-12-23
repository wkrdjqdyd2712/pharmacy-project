package com.my.pharmacy_back.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MetaDto {
    @JsonProperty("total_count")
    private Integer totalCount;
}

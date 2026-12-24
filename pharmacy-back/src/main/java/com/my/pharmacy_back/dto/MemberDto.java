package com.my.pharmacy_back.dto;

import com.my.pharmacy_back.entity.MemberEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MemberDto {
    private Long id;
    private String name;
    private String email;

    // dto -> entity
    public static MemberEntity toEntity(MemberDto dto){
        return MemberEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
    }

    // entity -> dto
    public static MemberDto toDto(MemberEntity entity) {
        return new MemberDto(
                entity.getId(),
                entity.getName(),
                entity.getEmail()
        );
    }
}

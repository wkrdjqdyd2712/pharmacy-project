package com.my.pharmacy_back.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pharmacy")
public class PharmacyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
    private String placeId;
    private String placeName;
    private String addressName;
    private String phone;
    private double latitude;
    private double longitude;
    private LocalDateTime createdAt;
    //DB 저장 바로 전에 호출
    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
    }
}

package com.team2.shopee_api.entity;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "banner")
public class BannerEntity extends AbstractEntity{
    @Column(name = "images")
    private String images;
}

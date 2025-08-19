package com.example.coindesk.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "currency_mapping")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Currency {
    @Id
    @Column(name = "code", length = 10, nullable = false)
    private String code;
    @Column(name = "name_zh", length = 50, nullable = false)
    private String nameZh;
}

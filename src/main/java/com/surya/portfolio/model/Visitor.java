package com.surya.portfolio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "visitors")
public class Visitor {

    @Id
    private String id = "counter";

    @Column(nullable = false)
    private long count = 0;
}
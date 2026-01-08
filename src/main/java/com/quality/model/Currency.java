package com.quality.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idCurrency;
    
    @Column(nullable = false, length = 3, unique = true)
    private String code;
    
    @Column(nullable = false, length = 100, unique = true)
    private String name;
    
    @Column(nullable = false, length = 5)
    private String symbol;
}

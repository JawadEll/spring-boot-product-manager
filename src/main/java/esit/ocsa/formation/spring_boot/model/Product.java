package esit.ocsa.formation.spring_boot.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter

    @Entity(name="Produit")
    public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id ;
        private String title ;
        private BigDecimal price ;
        private  Integer quantity ;


    }



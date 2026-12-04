    package com.foodflow.model.entity;


    import jakarta.persistence.*;
    import jakarta.validation.constraints.NotBlank;
    import jakarta.validation.constraints.NotNull;
    import lombok.Getter;
    import lombok.Setter;

    import java.math.BigDecimal;

    @Entity
    @Getter
    @Setter
    @Table(name = "products")
    public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Name cannot be blank")
        @Column(nullable = false)
        private String name;

        @NotBlank(message = "Description cannot be blank")
        @Column(nullable = false)
        private String description;

        @NotNull(message = "Price cannot be null")
        private BigDecimal price;

        @NotNull
        @Column(nullable = false)
        private Boolean active;

        @NotBlank(message = "Category cannot be blank")
        @Column(nullable = false)
        private String category;

        @Column(name = "image_url", columnDefinition = "TEXT")
        private String imageUrl;
    }

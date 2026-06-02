package com.nlp.annotation.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "text_pairs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TextPair {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String text1;

    @Column(columnDefinition = "TEXT")
    private String text2;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dataset_id", nullable = false)
    private Dataset dataset;
}

package com.triurg.backend.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "patients",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_patients_document",
                        columnNames = "document"
                )
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String document;

    @Column(nullable = false, length = 150)
    private String name;

    @OneToMany(
            mappedBy = "patient",
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            }
    )
    private List<EmergencyAttention> attentions = new ArrayList<>();

    public Patient() {
    }

    public Patient(String document, String name) {
        this.document = document;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<EmergencyAttention> getAttentions() {
        return attentions;
    }

    public void setAttentions(List<EmergencyAttention> attentions) {
        this.attentions = attentions;
    }
}
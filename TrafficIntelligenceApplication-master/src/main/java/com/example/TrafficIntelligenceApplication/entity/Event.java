package com.example.TrafficIntelligenceApplication.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clickId;

    private String eventType;
    // PAGE_VIEW, SCROLL, CLICK, EXIT, ENGAGED_10S
}
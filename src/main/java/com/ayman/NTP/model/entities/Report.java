package com.ayman.NTP.model.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;
@Getter
@Setter
@Entity
@Table(name = "reports")
@NoArgsConstructor
@AllArgsConstructor
public class Report
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false)
    private UUID id;
    @Column(name = "status" , length = 50 , nullable = false)
    @Enumerated(EnumType.STRING)
    private ReportStatus status;
    @Column(name = "type"  , length = 50 , nullable = false)
    @Enumerated(EnumType.STRING)
    private ReportType type;

    @Column(name = "note"  , nullable = true , columnDefinition = "TEXT")
    private String note;

    @Column(name = "car_details" , length = 50 , nullable = false)
    private String carDetails;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @CreationTimestamp
    @Column(name = "created_at"  )
    private LocalDateTime createdAt;
    @CreationTimestamp
    @Column(name = "updated_at" )
    private LocalDateTime updatedAt;
}

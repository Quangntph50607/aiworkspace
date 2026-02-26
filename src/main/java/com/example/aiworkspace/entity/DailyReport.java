package com.example.aiworkspace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "daily_reports", schema = "dbo")
public class DailyReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workspace_id")
    private Workspace workspace;

    @Column(name = "report_date")
    private LocalDate reportDate;

    @Nationalized
    @Lob
    @Column(name = "content")
    private String content;

    @Size(max = 50)
    @Nationalized
    @Column(name = "mood", length = 50)
    private String mood;

    @ColumnDefault("getdate()")
    @Column(name = "created_at")
    private Instant createdAt;

}
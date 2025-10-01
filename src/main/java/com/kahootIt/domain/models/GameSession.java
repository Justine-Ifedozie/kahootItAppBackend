package com.kahootIt.domain.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "game_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String joinCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;

    @Column(nullable = false)
    private boolean active;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "gameSession", cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<PlayerSession> playerSession = new ArrayList<>();

    @OneToMany(mappedBy = "gameSession",  cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<AnswerRecord> answers = new ArrayList<>();
}

package com.kahootIt.domain.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "player_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",  nullable = false)
    private User player;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_session_id",  nullable = false)
    private GameSession gameSession;

    @Column(nullable = false)
    private int score = 0;

}

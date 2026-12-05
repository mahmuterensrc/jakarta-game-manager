package sample.vao;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class Tournament implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long tournamentId;

    @NotNull
    private String tournamentName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @NotNull
    @Future(message = "Start date must be in the future")
    private ZonedDateTime startDate;

    @Transient
    private LocalDateTime uiStartDate;

    public LocalDateTime getUiStartDate() {
        return startDate != null ? startDate.toLocalDateTime() : null;
    }

    public void setUiStartDate(LocalDateTime uiStartDate) {
        this.uiStartDate = uiStartDate;
        if (uiStartDate != null) {
            this.startDate = uiStartDate.atZone(java.time.ZoneId.systemDefault());
        } else {
            this.startDate = null;
        }
    }

    @NotNull
    @Future
    private ZonedDateTime endDate;

    @Transient
    private LocalDateTime uiEndDate;

    public LocalDateTime getUiEndDate() {
        return endDate != null ? startDate.toLocalDateTime() : null;
    }

    public void setUiEndDate(LocalDateTime uiEndDate) {
        this.uiEndDate = uiEndDate;
        if (uiEndDate != null) {
            this.endDate = uiEndDate.atZone(java.time.ZoneId.systemDefault());
        } else {
            this.endDate = null;
        }
    }


    @Min(2)
    private int maxCapacity;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tournament_players", joinColumns = @JoinColumn(name = "tournament_id"))
    @Column(name = "player_name")
    private List<String> registeredPlayers = new ArrayList<>();

    public Tournament(String tournamentName, Game game, ZonedDateTime startDate, ZonedDateTime endDate, int maxCapacity) {
        this.tournamentName = tournamentName;
        this.game = game;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxCapacity = maxCapacity;
    }

    public int getCurrentRegistrationCount() {
        return registeredPlayers != null ? registeredPlayers.size() : 0;
    }


    public boolean isFull() {
        return getCurrentRegistrationCount() >= maxCapacity;
    }
}

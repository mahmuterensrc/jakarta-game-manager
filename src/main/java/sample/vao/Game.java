package sample.vao;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.ZonedDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@NamedQueries({
        @NamedQuery(
                name = "Game.getGames",
                query = "SELECT g FROM Game g"
        ),
        @NamedQuery(
                name = "Game.findById",
                query = "SELECT g FROM Game g WHERE g.gameId = :id"
        ),
        @NamedQuery(
                name = "Game.filterByYear",
                query = "SELECT g FROM Game g WHERE g.releaseYear BETWEEN :start AND :end"
        )
})
public class Game implements Serializable {

    @NotNull
    @Size(min = 2 , max = 60)
    private String title;

    //Will Become an Entity
    @NotNull
    private String publisher;

    @NotNull
    @Min(1950)
    private int releaseYear;

    //Will Become an Entity
    @NotNull
    private String genre;

    //Will Become an Entity
    @NotNull
    private String platform;

    @Id
    @GeneratedValue
    private long gameId;

    @Column(columnDefinition = "TEXT")
    private String details;

    private ZonedDateTime createDate;
    private ZonedDateTime lastUpdateDate;

    @PrePersist
    protected void onCreate() {
        this.createDate = ZonedDateTime.now();
        this.lastUpdateDate = this.createDate;
    }
    @PreUpdate
    protected void onUpdate() {
        this.lastUpdateDate = ZonedDateTime.now();
    }
}

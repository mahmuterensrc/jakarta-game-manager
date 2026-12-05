package sample.vao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Publisher {

    @Id
    @GeneratedValue
    private int publisherid ;

    @NotNull
    private String CEOName ;

    @NotNull
    private int foundYear;

    @NotNull
    private String country ;
}

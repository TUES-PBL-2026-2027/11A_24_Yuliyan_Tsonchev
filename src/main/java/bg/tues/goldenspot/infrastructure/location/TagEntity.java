package bg.tues.goldenspot.infrastructure.location;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tag")
public class TagEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    protected TagEntity() {
        // JPA needs an empty constructor
    }

    public TagEntity(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

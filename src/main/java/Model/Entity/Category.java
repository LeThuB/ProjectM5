package Model.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Long categoryId;

    @Column(name = "category_name", nullable = false)
    private String categoryName;


    private String description;

    @Column(nullable = false)
    private Boolean status = true;


}

package lk.ijse.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

@Entity
@Table(name = "person")
public class Person {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String address;


    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    // CascadeType.PERSIST: When you save a Person, it will also save all associated Orders.
    // CascadeType.MERGE: When you update a Person, it will also update all associated Orders.
    // CascadeType.REMOVE: When you delete a Person, it will also delete all associated Orders.
    // CascadeType.REFRESH: When you refresh a Person, it will also refresh all associated Orders.
    // CascadeType.DETACH: When you detach a Person, it will also detach all associated Orders.
    private List<Order> orders;
}

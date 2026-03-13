package lk.ijse.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

//From lombok
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Data // All Getter, Setter, ToString
@Builder

@Entity
@Table(name = "user_table")
public class User {
    @Id // represent primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;
    // IDENTITY: auto increment ex: 1, 2, 3
    // AUTO: auto generate ex: 1, 2, 3
    // SEQUENCE: use a database sequence (C001, C002, C003)
    // TABLE: use a table to generate unique IDs ex: 1, 2, 3
    // UUID: use a universally unique identifier (UUID) as the primary key ex: 550e8400-e29b-41d4-a716-446655440000

    @Column(name = "user_name", nullable = false, unique = true , length = 50)
    private String username;

    private String email;

    private String address;

    //1000.45
    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private NIC nic;
}

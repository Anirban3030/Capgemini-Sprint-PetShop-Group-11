<<<<<<< HEAD:backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/entity/Supplier.java
package com.capgemini_sprint_petshop_group11.backend.entity;
=======
package com.petshop.backend.entity;
>>>>>>> de3ebfa8d6ccb6f4ae5b5aad8dc85692c0cfc56b:backend/src/main/java/com/capgemini_sprint_petshop/backend/entity/Supplier.java

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

<<<<<<< HEAD:backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/entity/Supplier.java
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "suppliers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Supplier {

=======
@Entity
@Table(name = "suppliers")
public class Supplier {
>>>>>>> de3ebfa8d6ccb6f4ae5b5aad8dc85692c0cfc56b:backend/src/main/java/com/capgemini_sprint_petshop/backend/entity/Supplier.java
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "supplier_id")
    private Long supplierId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "contact_person", length = 50)
    private String contactPerson;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(length = 100)
    private String email;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    @ManyToMany(mappedBy = "suppliers")
    @JsonIgnore
    private List<Pet> pets;
<<<<<<< HEAD:backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/entity/Supplier.java

}
=======
    // Add Constructors, Getters, and Setters
}
>>>>>>> de3ebfa8d6ccb6f4ae5b5aad8dc85692c0cfc56b:backend/src/main/java/com/capgemini_sprint_petshop/backend/entity/Supplier.java

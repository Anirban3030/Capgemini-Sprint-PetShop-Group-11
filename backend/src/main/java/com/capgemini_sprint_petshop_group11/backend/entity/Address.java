<<<<<<< HEAD:backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/entity/Address.java
package com.capgemini_sprint_petshop_group11.backend.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "addresses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
=======
package com.capgemini_sprint_petshop.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Builder

@Entity
@Table(name = "addresses")
>>>>>>> de3ebfa8d6ccb6f4ae5b5aad8dc85692c0cfc56b:backend/src/main/java/com/capgemini_sprint_petshop/backend/entity/Address.java
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Long addressId;

<<<<<<< HEAD:backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/entity/Address.java
    private String street;
    private String city;
    private String state;
    private String zipCode;

}
=======
    @Column(length = 255)
    private String street;

    @Column(length = 100)
    private String city;

    @Column(length = 50)
    private String state;

    @Column(name = "zip_code", length = 20)
    private String zipCode;
}
>>>>>>> de3ebfa8d6ccb6f4ae5b5aad8dc85692c0cfc56b:backend/src/main/java/com/capgemini_sprint_petshop/backend/entity/Address.java

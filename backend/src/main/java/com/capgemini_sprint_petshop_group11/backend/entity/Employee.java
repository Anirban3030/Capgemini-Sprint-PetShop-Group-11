<<<<<<< HEAD:backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/entity/Employee.java
package com.capgemini_sprint_petshop_group11.backend.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
=======
package com.capgemini_sprint_petshop.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Builder

@Entity
@Table(name = "employees")
>>>>>>> de3ebfa8d6ccb6f4ae5b5aad8dc85692c0cfc56b:backend/src/main/java/com/capgemini_sprint_petshop/backend/entity/Employee.java
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(length = 50)
    private String position;

    @Column(name = "hire_date")
    @Temporal(TemporalType.DATE)
    private Date hireDate;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(length = 100)
    private String email;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    @ManyToMany(mappedBy = "employees")
    @JsonIgnore
    private List<Pet> pets;
<<<<<<< HEAD:backend/src/main/java/com/capgemini_sprint_petshop_group11/backend/entity/Employee.java

}
=======
}
>>>>>>> de3ebfa8d6ccb6f4ae5b5aad8dc85692c0cfc56b:backend/src/main/java/com/capgemini_sprint_petshop/backend/entity/Employee.java

package com.nihal.practice_35.__21.entity;


import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.util.List;

//@IdClass(UserDetailsCK.class)
@Entity
@Table(name = "user_details", schema = "ONBOARDING", uniqueConstraints = {
        @UniqueConstraint(columnNames = "phone"),// single Column unique constraint
        @UniqueConstraint(columnNames = {"user_nam", "email"}) // composite unique constraint
})
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE, region = "userDetailsCache")
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "id"
)
public class UserDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "unique_user_seq")
    @SequenceGenerator(name = "unique_user_seq", sequenceName = "db_seq_name", initialValue = 100, allocationSize = 5)
    // Comment it when used composite key concept
    private Long id;

     /* @EmbeddedId
    UserDetailsCK userDetailsCK;*/

    @Column(name = "user_name")
    private String name;
    private String email;
    private String phone;


    /**
     * By default, hibernate choose:
     * the Foreign Key (FK) name as : <field_name_id>
     * that’s why for "userAddress" it created the FK name as : user_address_id
     * <p>
     * Chooses the Primary Key (PK) of other table.
     * <p>
     * But If we need more control over it, we can use @JoinColumn annotation.
     *
     * @JoinColumn(name = "user_address_id")
     */

    @OneToOne(cascade = {CascadeType.ALL}, fetch = FetchType.LAZY)
   /* @JoinColumns({
      @JoinColumn(name = "address_street",referencedColumnName = "street"),
      @JoinColumn(name = "address_pin_code",referencedColumnName = "pinCode"),
    })*/
    @JoinColumn(name = "user_address_id")
    @JsonManagedReference
    private UserAddressEntity userAddress;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "office_address_id", referencedColumnName = "id")
    private UserOfficeAddressEntity userOfficeAddress;


    //    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
// @JoinColumn(name = "user_id_fk", referencedColumnName = "id")  // One -To-Many Unidirectional
    @OneToMany(mappedBy = "userDetails", cascade = CascadeType.ALL) // One-To-Many bidirectional
    @Column(name = "order_details")
    private List<OrderDetailsEntity> orderDetailsEntity;


    public List<OrderDetailsEntity> getOrderDetailsEntity() {
        return orderDetailsEntity;
    }

    public void setOrderDetailsEntity(List<OrderDetailsEntity> orderDetailsEntity) {
        this.orderDetailsEntity = orderDetailsEntity;
    }


    public UserOfficeAddressEntity getUserOfficeAddress() {
        return userOfficeAddress;
    }

    public void setUserOfficeAddress(UserOfficeAddressEntity userOfficeAddress) {
        this.userOfficeAddress = userOfficeAddress;
    }


    public UserAddressEntity getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(UserAddressEntity userAddress) {
        this.userAddress = userAddress;
    }

    public UserDetailsEntity() {
    }

    public UserDetailsEntity(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}



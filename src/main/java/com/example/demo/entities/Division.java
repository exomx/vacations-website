package com.example.demo.entities;

import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.LastModifiedDate;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="divisions")
@Getter
@Setter
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id")
    @JsonProperty("id")
    private long id;

    @Column(name = "division")
    @JsonProperty("division_name")
    private String division_name;

    @Column(name = "create_date")
    @JsonProperty("create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name = "last_update")
    @JsonProperty("last_update")
    @UpdateTimestamp
    private Date last_update;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false, insertable = false, updatable = false)
    private Country country;

    @Column(name = "country_id") // Maps this field to the 'country_id' column
    @JsonProperty("country_id")
    private Long country_id;

    @OneToMany(mappedBy = "division")
    private Set<Customer> customers = new HashSet<>();

    public Division(){
    }

    public void setCountry(Country country){
        this.country = country;
    }

}
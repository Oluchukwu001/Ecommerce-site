package oluGod.Ecommerce.app.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "wish_list")
public class WishList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long wishListId;
    @OneToMany(cascade = CascadeType.ALL,orphanRemoval =true,fetch = FetchType.LAZY)
    private List<Product> productList=new ArrayList<>();
    @OneToOne
    @JsonBackReference
    private  User user;
}

package oluGod.Ecommerce.app.dto;

import lombok.Builder;
import lombok.Data;
import oluGod.Ecommerce.app.model.Address;
import oluGod.Ecommerce.app.model.Cart;
import oluGod.Ecommerce.app.enums.UserRole;
import oluGod.Ecommerce.app.model.WishList;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
public class UserDTo {
    private Long userId;

    private String name;


    private String Email;

    private String phoneNumber;

    private Cart cart;

    private UserRole role;

    private List<Address> addressList;


    private WishList wishList;

    private LocalDateTime createdAt;
}

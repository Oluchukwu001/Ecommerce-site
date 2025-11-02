package oluGod.Ecommerce.app.Request;

import lombok.Data;
import oluGod.Ecommerce.app.model.Address;
import oluGod.Ecommerce.app.enums.UserRole;

import java.util.List;

@Data
public class UserRequest {
    private Long userId;

    private String name;

    private String  password;


    private String email;

    private String phoneNumber;



//    private UserRole role;
//
//    private List<Address> addressList;
}

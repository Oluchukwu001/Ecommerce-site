package oluGod.Ecommerce.app.service;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Request.UserRequest;
import oluGod.Ecommerce.app.exceptions.AlreadyExistException;
import oluGod.Ecommerce.app.exceptions.InvalidException;
import oluGod.Ecommerce.app.exceptions.NotFoundException;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.Cart;
import oluGod.Ecommerce.app.model.User;
import oluGod.Ecommerce.app.repository.CartRepository;
import oluGod.Ecommerce.app.repository.UserRepository;
import oluGod.Ecommerce.app.validation.EmailValidation;
import oluGod.Ecommerce.app.validation.PasswordValidation;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final CartRepository cartRepository;

    public User createUser(UserRequest request){
        User user=new User();
        if(!PasswordValidation.isValidPassword(request.getPassword())){
            throw new InvalidException("password must be at least 8 characters");
        }
        if(!EmailValidation.isValidEmail(request.getEmail())){
            throw new InvalidException("invalid email");
        }

        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setName(request.getName());
//        user.setAddressList(request.getAddressList());
//        user.setRole(request.getRole());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setCreatedAt(LocalDateTime.now());
        User savedUser=userRepository.save(user);
        Cart cart =new Cart();
        cart.setUser(savedUser);
        user.setCart(cart);
        cart.setTotalPrice(0.0);

        return userRepository.save(savedUser);
    }


    public User editUser(Long userId, UserRequest request){
        User user=findUserById(userId);
        if(request.getPhoneNumber()!=null && !request.getPhoneNumber().isBlank()){
            User foundUser=userRepository.findByPhoneNumber(request.getPhoneNumber());
            if(foundUser==null){
                user.setPhoneNumber(request.getPhoneNumber());
            }
            if(foundUser!=null){
                throw new AlreadyExistException("phone number already exists");
            }
        }
        if(request.getEmail()!=null && !request.getEmail().isBlank()){
            User foundUser=userRepository.findByEmail(request.getEmail());
            if (foundUser==null){
                if(!EmailValidation.isValidEmail(request.getEmail())){
                    throw new InvalidException("Invalid email");
                }
                user.setEmail(request.getEmail());
            }
            if(foundUser!=null){
                throw new AlreadyExistException("email already exists");
            }
        }
        if(!request.getPassword().isBlank() && request.getPassword()!=null){
            if(!PasswordValidation.isValidPassword(request.getPassword())){
                throw new InvalidException("Password must be at least 8 characters");
            }
            user.setPassword(request.getPassword());
        }
        if(!request.getName().isBlank() && request.getName()!=null){

            user.setName(request.getName());
        }
       return userRepository.save(user);
    }


    public User findUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("user not found"));
    }

    public List<User> getAllUsers(){
        List<User> users=userRepository.findAll();
        if(users.isEmpty()){
            throw new NotFoundException("Users not found");
        }
        return users ;
    }

    public void deleteUser(Long userId){
       userRepository.findById(userId).ifPresentOrElse(userRepository::delete,()->{
           throw new NotFoundException("user not found");
       });
    }
}

package oluGod.Ecommerce.app.controller;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Response.ApiResponse;
import oluGod.Ecommerce.app.model.Address;
import oluGod.Ecommerce.app.service.address.AddressService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@RestController
@RequestMapping("${api.prefix}/addresses")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;

    @PostMapping
    public ResponseEntity<ApiResponse> createAddress(@RequestBody Address address){
        try {
            addressService.createAddress(address);
            return ResponseEntity.ok(new ApiResponse("successfully created",null));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(), INTERNAL_SERVER_ERROR));
        }
    }

//    public ResponseEntity<ApiResponse> edit(@PathVariable Long addressId,@RequestBody Address address){
//
//    }


}

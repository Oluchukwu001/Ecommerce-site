package oluGod.Ecommerce.app.service.address;

import oluGod.Ecommerce.app.model.Address;

import java.util.List;

public interface IAddress {
    Address createAddress(Address address);
    Address editAddress(Long addressId, Address address);
    Address getAddress(Long addressId);
    List<Address> addresses();
}

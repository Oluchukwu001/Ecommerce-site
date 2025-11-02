package oluGod.Ecommerce.app.service.address;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.exceptions.NotFoundException;
import oluGod.Ecommerce.app.model.Address;
import oluGod.Ecommerce.app.repository.AddressRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService implements IAddress {
    private final AddressRepository addressRepository;


    @Override
    public Address createAddress(Address address) {
        Address address1=new Address();
        if(address!=null){
            address1.setUser(address.getUser());
            address1.setCity(address.getCity());
            address1.setStreet(address.getStreet());
            address1.setState(address.getState());
            address1.setCountry(address.getCountry());
            address1.setZipCode(address.getZipCode());
        }
        return addressRepository.save(address1);
    }

    @Override
    public Address editAddress(Long addressId, Address address) {
        Address address1=getAddress(addressId);
        if(address.getStreet()!=null){
            address1.setStreet(address.getStreet());
        }
        if(address.getCity()!=null){
            address1.setCity(address.getCity());
        }
        if(address.getZipCode()!=null){
            address1.setZipCode(address.getZipCode());
        }
        if (address.getState() != null) {
            address1.setState(address.getState());
        }
        if(address.getCountry()!=null){
            address1.setCountry(address.getCountry());
        }
        return addressRepository.save(address1);
    }

    @Override
    public Address getAddress(Long addressId) {
        return addressRepository.findById(addressId).orElseThrow(()->new NotFoundException("address not found"));
    }

    @Override
    public List<Address> addresses() {
        return addressRepository.findAll();
    }
}

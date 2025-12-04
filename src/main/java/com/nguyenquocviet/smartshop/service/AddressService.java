package com.nguyenquocviet.smartshop.service;

import java.util.List;

import com.nguyenquocviet.smartshop.entity.Address;
import com.nguyenquocviet.smartshop.payloads.AddressDTO;

public interface AddressService {
    AddressDTO createAddress(AddressDTO addressDTO);

    List<AddressDTO> getAddresses();

    AddressDTO getAddress(Long addressId);

    AddressDTO updateAddress(Long addressId, Address address);

    String deleteAddress(Long addressId);
}

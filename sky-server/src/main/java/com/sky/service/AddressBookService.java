package com.sky.service;

import com.sky.entity.AddressBook;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AddressBookService {

    /**
     * Add new address book
     * @param addressBook
     */
    void addAddressBook(AddressBook addressBook);

    /**
     * list address of current user
     * @return
     */
    List<AddressBook> listAddress();

    /**
     * show default address
     * @return
     */
    AddressBook listDefault();

    /**
     * list by address id
     * @param addressId
     * @return
     */
    AddressBook listByAddressId(Long addressId);

    /**
     * update address
     * @param addressBook
     */
    void updateAddress(AddressBook addressBook);

    /**
     * delete address
     */
    void deleteAddress(Long id);

    /**
     * set default address
     * @param addressBook
     */
    void setDefault(AddressBook addressBook);
}

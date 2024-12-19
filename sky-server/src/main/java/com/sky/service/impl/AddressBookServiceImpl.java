package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.entity.AddressBook;
import com.sky.mapper.AddressBookMapper;
import com.sky.service.AddressBookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class AddressBookServiceImpl implements AddressBookService {

    @Autowired
    private AddressBookMapper addressBookMapper;

    @Override
    public void addAddressBook(AddressBook addressBook) {
        Long userId = BaseContext.getCurrentId();
        addressBook.setUserId(userId);
        List<AddressBook> list = addressBookMapper.list(addressBook);
        addressBook.setIsDefault(0);
        addressBookMapper.insert(addressBook);
    }

    /**
     * list address of current user
     *
     * @return
     */
    @Override
    public List<AddressBook> listAddress() {
        Long userId = BaseContext.getCurrentId();
        AddressBook addressBook = AddressBook.builder()
                .userId(userId)
                .build();
        return addressBookMapper.list(addressBook);
    }

    /**
     * show default address
     *
     * @return
     */
    @Override
    public AddressBook listDefault() {
        AddressBook addressBook = AddressBook.builder()
                .userId(BaseContext.getCurrentId())
                .isDefault(1)
                .build();
        List<AddressBook> list = addressBookMapper.list(addressBook);
        if (list != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override
    public AddressBook listByAddressId(Long addressId) {
        AddressBook addressBook = AddressBook.builder()
                .id(addressId)
                .build();
        List<AddressBook> list = addressBookMapper.list(addressBook);
        return list.get(0);
    }

    @Override
    public void updateAddress(AddressBook addressBook) {
        addressBookMapper.update(addressBook);
    }

    @Override
    public void deleteAddress(Long id) {
        addressBookMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void setDefault(AddressBook addressBook) {
        //set all the address of current user not default
        Long userId = BaseContext.getCurrentId();
        addressBookMapper.updateNotDefault(userId);
        //set current address default
        addressBookMapper.updateDefault(addressBook.getId());
    }
}

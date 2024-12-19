package com.sky.controller.user;

import com.sky.entity.AddressBook;
import com.sky.result.Result;
import com.sky.service.AddressBookService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/addressBook")
@Slf4j
@Api(tags = "AddressBook-Controller")
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    /**
     * add a new address
     * @param addressBook
     * @return
     */
    @PostMapping
    public Result add(@RequestBody AddressBook addressBook){
        log.info("add new address book");
        addressBookService.addAddressBook(addressBook);
        return Result.success();
    }

    /**
     * list address of current user
     * @return
     */
    @GetMapping("/list")
    public Result<List<AddressBook>> list(){
        log.info("list address of current user");
        List<AddressBook> list = addressBookService.listAddress();
        return Result.success(list);
    }

    /**
     * list default address of current user
     * @return
     */
    @GetMapping("/default")
    public Result<AddressBook> listDefault(){
        log.info("list default address of current user");
        AddressBook addressBook = addressBookService.listDefault();
        return Result.success(addressBook);
    }

    /**
     * list by addressId
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public Result<AddressBook> listByAddressId(@PathVariable Long id){
        log.info("list address by id: {}", id);
        AddressBook addressBook = addressBookService.listByAddressId(id);
        return Result.success(addressBook);
    }

    /**
     * update address
     * @param addressBook
     * @return
     */
    @PutMapping
    public Result updateAddress(@RequestBody AddressBook addressBook){
        log.info("update address");
        addressBookService.updateAddress(addressBook);
        return Result.success();
    }

    @DeleteMapping
    public Result deleteAddress(Long id){
        log.info("delete address");
        addressBookService.deleteAddress(id);
        return Result.success();
    }

    @PutMapping("/default")
    public Result setDefault(@RequestBody AddressBook addressBook){
        log.info("set default address");
        addressBookService.setDefault(addressBook);
        return Result.success();
    }
}

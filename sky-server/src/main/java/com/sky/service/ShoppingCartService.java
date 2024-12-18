package com.sky.service;

import com.sky.dto.ShoppingCartDTO;
import org.springframework.stereotype.Service;

@Service
public interface ShoppingCartService {

    /**
     * Adds a setmeal or dish to the shopping cart.
     *
     * @param shoppingCartDTO The data transfer object containing details of the item to be added to the shopping cart.
     *                        It includes dishId, setmealId, and dishFlavor necessary for identifying and customizing the item.
     */
    void addIntoShoppingCart(ShoppingCartDTO shoppingCartDTO);
}

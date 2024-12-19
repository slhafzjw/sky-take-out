package com.sky.controller.user;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.result.Result;
import com.sky.service.ShoppingCartService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/shoppingCart")
@Slf4j
@Api(tags = "ShoppingCart-Controller")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService shoppingCartService;

    /**
     * Adds an item into the shopping cart.
     *
     * @param shoppingCartDTO The data transfer object encapsulating the details of the item to be added.
     *                       Includes 'dishId' for individual dishes, 'setmealId' for set meals, and 'dishFlavor' to specify dish flavors if applicable.
     * @return A {@link Result} indicating the outcome of the operation, with a success code and no specific data content.
     */
    @PostMapping("/add")
    @ApiOperation("add into shopping cart")
    public Result add(@RequestBody ShoppingCartDTO shoppingCartDTO){
        log.info("add into shopping cart, details: {}",shoppingCartDTO);
        shoppingCartService.addIntoShoppingCart(shoppingCartDTO);
        return Result.success();
    }

    /**
     * list the shopping cart of current user
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("list shopping cart")
    public Result<List<ShoppingCart>> list(){
        log.info("list shopping cart");
        List<ShoppingCart> list = shoppingCartService.listShoppingCart();
        return Result.success(list);
    }

    /**
     * clean shopping cart
     * @return
     */
    @DeleteMapping("/clean")
    @ApiOperation("clean the shopping cart")
    public Result clean(){
        log.info("clean shopping cart");
        shoppingCartService.cleanShoppingCart();
        return Result.success();
    }

    /**
     * subtract an item from the shopping cart
     * @param shoppingCartDTO
     * @return
     */
    @PostMapping("/sub")
    @ApiOperation("subtract an item from the shopping cart")
    public Result sub(@RequestBody ShoppingCartDTO shoppingCartDTO){
        shoppingCartService.subtractFromShoppingCart(shoppingCartDTO);
        return Result.success();
    }
}

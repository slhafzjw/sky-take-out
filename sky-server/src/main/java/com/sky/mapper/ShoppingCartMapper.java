package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {

    /**
     * Retrieves a list of shopping carts based on a given ShoppingCart instance.
     * This method is typically used to fetch carts matching specific criteria
     * encapsulated within the provided ShoppingCart object.
     *
     * @param shoppingCart An instance of ShoppingCart containing criteria
     *                     for the search. The fields within this object may be
     *                     used to filter or customize the retrieval of shopping carts.
     * @return A list of ShoppingCart instances that match the criteria specified
     * in the input ShoppingCart object. If no carts match, an empty list is returned.
     */
    List<ShoppingCart> list(ShoppingCart shoppingCart);

    /**
     * update the item number by item's id
     * @param shoppingCart
     */
    @Update("update sky_take_out.shopping_cart set number = #{number} where id = #{id}")
    void updateNumberById(ShoppingCart shoppingCart);

    /**
     * insert a new item into the shopping cart
     * @param shoppingCart
     */
    @Insert("insert into sky_take_out.shopping_cart(name, image, user_id, dish_id, setmeal_id, dish_flavor, amount, create_time) " +
            "values (#{name},#{image},#{userId},#{dishId},#{setmealId},#{dishFlavor},#{amount},#{createTime})")
    void insert(ShoppingCart shoppingCart);

    /**
     * clean shopping cart
     * @param userId
     */
    @Delete("delete from sky_take_out.shopping_cart where user_id = #{userId}")
    void clean(Long userId);

    /**
     * delete the item that number is 0 from the shopping cart
     * @param shoppingCart
     */
    void delete(ShoppingCart shoppingCart);

    /**
     * delete shopping cart by user id
     * @param userId
     */
    @Delete("delete from sky_take_out.shopping_cart where user_id = #{userId}")
    void deleteByUserId(Long userId);

    /**
     * insert all the shopping cart data
     * @param shoppingCartList
     */
    void insertBatch(List<ShoppingCart> shoppingCartList);
}

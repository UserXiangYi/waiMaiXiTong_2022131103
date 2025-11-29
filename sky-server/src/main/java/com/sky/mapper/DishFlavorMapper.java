package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishFlavorMapper {
    //批量插入口味数据
    void insertBatch(List<DishFlavor> flavors);
    //根据dishid删除
    @Delete("delete from sky_take_out.dish_flavor where  dish_id=#{dishId}")
    void deleteByDishId(Long dishId);
    //批量删除口味数据
    void deleteByDishIds(List<Long> dishIds);
    //菜品id查询对应的口味数据
    @Select("select * from sky_take_out.dish_flavor where dish_id =#{dishId}")
    List<DishFlavor> getById(Long dishId);
}

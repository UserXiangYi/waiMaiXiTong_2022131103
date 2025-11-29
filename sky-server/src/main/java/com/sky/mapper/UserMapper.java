package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

@Mapper
public interface UserMapper {
    @Select("select * from user where openid=#{openid}")
    User getByOpenId(String openid);

    void insert(User user);

    @Select("select * from user where id=#{id};")
    User getById(Long userId);

    //根据动态条件查询user数量
    Integer countByMap(Map map);
}

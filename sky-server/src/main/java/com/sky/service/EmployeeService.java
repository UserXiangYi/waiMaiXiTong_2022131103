package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    //新增员工
    void save(EmployeeDTO employeeDTO);
    //分页查询
    PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO);
    //启动或禁用员工
    void startOrStop(Integer status, long id);
    //根据id查询员工
    Employee getById(Long id);

    void update(EmployeeDTO employeeDTO);
}

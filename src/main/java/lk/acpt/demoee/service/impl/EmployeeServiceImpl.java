package lk.acpt.demoee.service.impl;

import lk.acpt.demoee.db.DBConnection;
import lk.acpt.demoee.dto.EmployeeDto;
import lk.acpt.demoee.service.EmployeeService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        try {

            Connection connection = DBConnection.getDbConnection().getConnection();

            //create the dynamic query
            PreparedStatement stm =
                    connection.prepareStatement("insert into employees(emp_nic, emp_name, emp_age, salary) values(?, ?, ?, ?)");
            stm.setObject(1, employeeDto.getNic());
            stm.setObject(2, employeeDto.getName());
            stm.setObject(3, employeeDto.getAge());
            stm.setObject(4, employeeDto.getSalary());

            //execute the query
            int i = stm.executeUpdate();

            System.out.println(i + " Employee Inserted Successfully");

            if (i > 0) {
                return employeeDto;
            } else {
                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean deleteEmployee(String nic) {
        try {
            Connection connection = DBConnection.getDbConnection().getConnection();

            PreparedStatement stm = connection.prepareStatement(
                    "DELETE FROM employees WHERE emp_nic = ?"
            );
            stm.setObject(1, nic);

            int result = stm.executeUpdate();
            return result > 0;

        } catch ( SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDto updateEmployee(EmployeeDto employeeDto) {
        try {
            Connection connection = DBConnection.getDbConnection().getConnection();

            PreparedStatement stm = connection.prepareStatement(
                    "UPDATE employees SET emp_name = ?, emp_age = ?, salary = ? WHERE emp_nic = ?"
            );
            stm.setObject(1, employeeDto.getName());
            stm.setObject(2, employeeDto.getAge());
            stm.setObject(3, employeeDto.getSalary());
            stm.setObject(4, employeeDto.getNic());

            int i = stm.executeUpdate();
            return i > 0 ? employeeDto : null;

        } catch ( SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {

        List<EmployeeDto> list = new ArrayList<>();

        try {
            Connection connection = DBConnection.getDbConnection().getConnection();
            PreparedStatement stm =
                    connection.prepareStatement("SELECT * FROM employees");

            ResultSet rst = stm.executeQuery();

            while (rst.next()) {
                EmployeeDto dto = new EmployeeDto(
                        rst.getString("emp_nic"),
                        rst.getString("emp_name"),
                        rst.getInt("emp_age"),
                        rst.getDouble("salary")
                );
                list.add(dto);
            }

            return list;

        } catch ( SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDto searchEmployee(String nic) {
        try {
            Connection connection = DBConnection.getDbConnection().getConnection();

            PreparedStatement stm = connection.prepareStatement(
                    "SELECT * FROM employees WHERE emp_nic = ?"
            );
            stm.setObject(1, nic);

            ResultSet rst = stm.executeQuery();

            if (rst.next()) {
                return new EmployeeDto(
                        rst.getString("emp_nic"),
                        rst.getString("emp_name"),
                        rst.getInt("emp_age"),
                        rst.getDouble("salary")
                );
            }

            return null;

        } catch ( SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


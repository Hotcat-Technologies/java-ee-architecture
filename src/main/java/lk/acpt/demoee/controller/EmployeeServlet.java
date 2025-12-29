package lk.acpt.demoee.controller;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.acpt.demoee.dto.EmployeeDto;
import lk.acpt.demoee.service.EmployeeService;
import lk.acpt.demoee.service.impl.EmployeeServiceImpl;

import java.io.IOException;
import java.util.List;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet{

    private final EmployeeService service = new EmployeeServiceImpl();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nic = req.getParameter("nic");

        if (nic == null || nic.isEmpty()) {
            List<EmployeeDto> allEmployee = service.getAllEmployee();
            String json = gson.toJson(allEmployee);
            resp.getWriter().write(json);
        }
        else {
            EmployeeDto employee = service.searchEmployee(nic);
            if (employee != null) {
                String json = gson.toJson(employee);
                resp.getWriter().write(json);
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().write("{\"message\":\"Employee not found\"}");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EmployeeDto employeeDto = gson.fromJson(req.getReader(), EmployeeDto.class);
        EmployeeDto savedEmployee = service.saveEmployee(employeeDto);

        if (savedEmployee != null) {
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write("Employee created successfully");
        } else {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EmployeeDto employeeDto = gson.fromJson(req.getReader(), EmployeeDto.class);
        EmployeeDto updated = service.updateEmployee(employeeDto);

        if (updated != null) {
            resp.getWriter().write("Employee updated successfully");
        } else {
            resp.getWriter().write("Failed to update Employee");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        boolean result = false;

        if (idParam != null) {
            try {
                result = service.deleteEmployee(idParam);
            } catch (NumberFormatException e) {
                result = false;
            }
        }

        resp.getWriter().write(result ? "Employee deleted successfully" : "Invalid or missing Employee NIC");
    }
}

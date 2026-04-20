package com.hackathon.controller;

import com.hackathon.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {
    private List<Employee> employeeList = new ArrayList<>();

    public EmployeeController() {
        Employee ep1 = new Employee();
        ep1.setId("SV001"); ep1.setFullName("Nguyễn Văn A"); ep1.setPosition("Developer"); ep1.setSalary(5000); ep1.setAvatar("Hiển thị hình ảnh");
        Employee ep2 = new Employee();
        ep2.setId("SV002"); ep2.setFullName("Nguyễn Văn B"); ep2.setPosition("Tester"); ep2.setSalary(5000); ep2.setAvatar("Hiển thị hình ảnh");
        Employee ep3 = new Employee();
        ep3.setId("SV003"); ep3.setFullName("Nguyễn Văn C"); ep3.setPosition("Developer"); ep3.setSalary(5000); ep3.setAvatar("Hiển thị hình ảnh");

        employeeList.add(ep1);
        employeeList.add(ep2);
        employeeList.add(ep3);
    }

    @GetMapping("/employee-list")
    public String listEquipments(Model model) {
        model.addAttribute("employees", employeeList);
        return "employee-list";
    }

    @GetMapping("/employee/new")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping("/employee")
    public String saveEquipment(@ModelAttribute("employee") Employee employeeItem) {
        employeeList.add(employeeItem);

        return "redirect:/employee-list";
    }
}


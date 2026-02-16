package com.example.Company_Project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MainController {
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/add_emp")
    public String add_emp(Model model){
        model.addAttribute("employee",new Employee());
        model.addAttribute("departments",departmentRepository.findAll());
        return "add_emp";
    }
    @PostMapping("/add_emp")
    public String add_emp(@ModelAttribute Employee employee){
        employeeRepository.save(employee);
        return "redirect:/";
    }
    @GetMapping("/add_dept")
    public String add_dept(Model model){
        model.addAttribute("department",new Department());
        model.addAttribute("departments",departmentRepository.findAll());
        return "add_dept";
    }
    @PostMapping("/add_dept")
    public String add_dept(@ModelAttribute Department department){
        departmentRepository.save(department);
        return "redirect:/add_dept";
    }
    @GetMapping("/edit_dept/{id}")
    public String edit_dept(@PathVariable Long id,Model model){
        model.addAttribute("department",departmentRepository.findById(id).orElse(null));
        return "edit_dept";
    }
    @PostMapping("/edit_dept")
    public String edit_dept(Department department){
        departmentRepository.save(department);
        return "redirect:/dept_details";
    }
    @GetMapping("/delete_dept/{id}")
    public String delete_dept(@PathVariable Long id){
        departmentRepository.deleteById(id);
        return "redirect:/dept_details";
    }
    @GetMapping("/edit_emp/{id}")
    public String edit_emp(@PathVariable Long id, Model model){
        model.addAttribute("departments",departmentRepository.findAll());
        model.addAttribute("employee",employeeRepository.findById(id));
        return "edit_emp";
    }
    @PostMapping("/edit_emp")
    public String edit_emp(Employee employee){
        employeeRepository.save(employee);
        return "redirect:/emp_details";
    }
    @GetMapping("/delete_emp/{id}")
    public String delete_emp(@PathVariable Long id){
        employeeRepository.deleteById(id);
        return "redirect:/emp_details";
    }
    @GetMapping("/emp_details")
    public String emp_details(Model model){
        model.addAttribute("employees",employeeRepository.findAll());
        model.addAttribute("departments",departmentRepository.findAll());
        return "emp_details";
    }
    @GetMapping("/dept_details")
    public String dept_details(Model model){
        model.addAttribute("departments",departmentRepository.findAll());
        return "dept_details";
    }
}

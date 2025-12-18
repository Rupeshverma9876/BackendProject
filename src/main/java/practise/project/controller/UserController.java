package practise.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import practise.project.dto.Userdto;
import practise.project.dto.Userresponse;
import practise.project.entity.User;
import practise.project.service.UserService;
@RestController
@RequestMapping("/student")
public class UserController{
	@Autowired
	private UserService service;
	@PostMapping
    public Userresponse addStudent(@RequestBody Userdto udto) {
        return service.addstudentdetail(udto);
    }
	@GetMapping("/pagin")
    public Page<User> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return service.getStudents(page, size);
    }

    @GetMapping("/all")
    public List<Userresponse> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Userresponse getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        service.deletestudentdetail(id);
    }

	
}
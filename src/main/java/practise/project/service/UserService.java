package practise.project.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import practise.project.dto.Userdto;
import practise.project.dto.Userresponse;
import practise.project.entity.User;
import practise.project.repository.UserRepository;

@Service
public class UserService{
		@Autowired
		private UserRepository repo;
		@Autowired
	    private PasswordEncoder passwordEncoder;
		
		public Userresponse addstudentdetail(Userdto udto) {
			User u  = new User();
			u.setName(udto.getName());
			u.setEmail(udto.getEmail());
			u.setAddress(udto.getAddress());
			u.setMobile(udto.getMobile());
			u.setPassword(passwordEncoder.encode(udto.getPassword()));
			User hello = repo.save(u);
			
			Userresponse uresponse = new Userresponse();
			uresponse.setName(hello.getName());
			uresponse.setEmail(hello.getEmail());
			uresponse.setAddress(hello.getAddress());
			uresponse.setId(hello.getId());
			return uresponse;
			
			
		}
		
		public List<Userresponse> getAllStudents() {
		    List<User> students = repo.findAll(); 
		    List<Userresponse> dtos = new ArrayList<>();

		    for (User s : students) { 
		    	Userresponse dto = new Userresponse(); 
		        dto.setId(s.getId());          
		        dto.setName(s.getName());
		        dto.setEmail(s.getEmail());
		        dto.setAddress(s.getAddress());
		        dtos.add(dto);                 
		    }

		    return dtos; 
		}
		public  Userresponse getStudentById(Long id) {
	        User s = repo.findById(id)
	                        .orElseThrow(() -> new RuntimeException("Student not found"));
	        Userresponse dto = new Userresponse();
	        dto.setId(s.getId());
	        dto.setName(s.getName());
	        dto.setEmail(s.getEmail());
	        dto.setAddress(s.getAddress());
	        return dto;
	    }

		public void deletestudentdetail(Long id) {
			repo.deleteById(id);
			}
		 public Page<User> getStudents(int page, int size) {

		        Pageable pageable = PageRequest.of(page, size);

		        return repo.findAll(pageable);
		    }
		
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
}
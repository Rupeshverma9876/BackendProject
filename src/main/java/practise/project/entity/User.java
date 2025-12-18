package practise.project.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
@EntityListeners(AuditingEntityListener.class)
public class User{
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private String password;   
	    private String mobile;
	    private String email;
	    private String address;
	    private String  role;
	    

	    public String getRole() {
			return role;
		}
		public void setRole(String role) {
			this.role = role;
		}
		private String schoolName = "Default School";  
	    private String schoolCode = "secret_code_123";
	    @CreatedDate
	    @Column(updatable = false)
	    private LocalDateTime createdAt;

	    @LastModifiedDate
	    private LocalDateTime updatedAt;
	    @CreatedBy
	    private String mainebanayahai;
	    @LastModifiedBy
	    private String maichangekarunganame;
	    
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}
		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
		public LocalDateTime getUpdatedAt() {
			return updatedAt;
		}
		public void setUpdatedAt(LocalDateTime updatedAt) {
			this.updatedAt = updatedAt;
		}
		public String getMainebanayahai() {
			return mainebanayahai;
		}
		public void setMainebanayahai(String mainebanayahai) {
			this.mainebanayahai = mainebanayahai;
		}
		public String getMaichangekarunganame() {
			return maichangekarunganame;
		}
		public void setMaichangekarunganame(String maichangekarunganame) {
			this.maichangekarunganame = maichangekarunganame;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getMobile() {
			return mobile;
		}
		public void setMobile(String mobile) {
			this.mobile = mobile;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getSchoolName() {
			return schoolName;
		}
		public void setSchoolName(String schoolName) {
			this.schoolName = schoolName;
		}
		public String getSchoolCode() {
			return schoolCode;
		}
		public void setSchoolCode(String schoolCode) {
			this.schoolCode = schoolCode;
		}
	    	
	    
}
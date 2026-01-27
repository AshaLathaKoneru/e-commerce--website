
	package com.example.demo.models;


	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.validation.constraints.Email;
	import jakarta.validation.constraints.Size;

	@Entity
	public class users {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer id;
		@Email
		private String email;
		@Size(min = 4, max = 10)
		private String password;
		public users(Integer id, @Email String email, @Size(min = 4, max = 10) String password) {
			super();
			this.id = id;
			this.email = email;
			this.password = password;
		}
		public users() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Integer getId() {
			return id;
		}
		public void setId(Integer id) {
			this.id = id;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public Object getAddress() {
			// TODO Auto-generated method stub
			return null;
		}
		public void setAddress(users address) {
			// TODO Auto-generated method stub
			
		}
		
}

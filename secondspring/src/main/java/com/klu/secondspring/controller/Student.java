package com.klu.secondspring.controller;

import java.util.List;
import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student {
	// This is Student Data Source
private final List<Students> student = new ArrayList<Students>();

public Student() {
	student.add(new Students(101,"Praval","HTI"));
	student.add(new Students(102,"Sahit","CSE-1"));
	student.add(new Students(103,"Suneetha","HTE"));
}

@GetMapping("/students")
public List<Students> getAllStudents(){
	return student;
}

@GetMapping("/students/{id}")
public Students getById(@PathVariable int id) {
	Students s =findById(id);
	return s;
}

 // Create Students
@PostMapping("/students")
public String addStudent(@RequestBody Students newStudents) {

	if(findById(newStudents.id) != null) {
		return "Student Already Present";
	}
	student.add(newStudents);
	return "Student added Successfully";
}

   // Update by ID
@PutMapping("/students/{id}")
public String updateById(@PathVariable int id,@RequestBody Students updateStudents) {
Students existing = findById(id);
if(existing == null) {
	return "Record Not Found";
}
existing.name = updateStudents.name;
existing.dept = updateStudents.dept;

return "Update student successfully"+existing.id;
 
}

   // Delete by ID
 
@DeleteMapping("/students/{id}")
public String delById(@PathVariable int id) {
Students s = findById(id);
if(s == null) {
	return "Student Not Found";
}
student.remove(s);

return "Student Record Deleted Successfully"+":"+s.id;
 
}





// Helper
  private Students findById(int id) {
	  for(Students s : student) {
		  if(s.id == id) return s;
	  }
	  return null;
  }

}

class Students {
	public int id;
	public String name;
	public String dept;
	
	public  Students() {}
	
	public Students(int id, String name,String dept) {
		this.id = id;
		this.name = name;
		this.dept = dept;
	}
}
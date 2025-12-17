package com.cjc.StudentController;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.model.Student;

@RestController
public class StudentController {
	
	@RequestMapping(value = "/student")
	public Student Stu() {
		
		
		Student st=new Student(10,"ABC",78.96);
		return st;
	}
	
	@RequestMapping(value = "/all")
	public List<Student>l1(){
		Student st1=new Student(1012, "Abc", 78.56);
		Student st2=new Student(1013, "XYz", 98.36);
		Student st3=new Student(1014, "Pqr", 96.32);
		
		List<Student> list = Arrays.asList(st1,st2,st3);
		
		return list;
	}
	@RequestMapping(value = "/hello")
	public String hello() {
		String msg ="String Type Method Called";
		return msg;
	}

}

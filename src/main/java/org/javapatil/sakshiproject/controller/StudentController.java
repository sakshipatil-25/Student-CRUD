package org.javapatil.sakshiproject.controller;

import java.util.List;

import org.javapatil.sakshiproject.model.StudentForm;
import org.javapatil.sakshiproject.service.StudentService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping(value="students")
public class StudentController {
	private StudentService studentService;
	
	@GetMapping
	public List<StudentForm> getStudListCtrl()
	{
		List<StudentForm> studList=studentService.getStudListService();
		return studList;
	}
	
	@GetMapping(value="/{snum}")
	public StudentForm getStudBySnoCtrl(@PathVariable(value="snum")int sno)
	{
		StudentForm studentForm=studentService.getStudBySnoService(sno);
		return studentForm;
	}
	
	@PostMapping
	public void insertStudCtrl(@RequestBody StudentForm studentForm)
	{
		studentService.insertStudService(studentForm);
	}
	
	@PutMapping
	public void updateStudCtrl(@RequestBody StudentForm studentForm)
	{
		studentService.updateStudService(studentForm);
	}
	
	@DeleteMapping("/{snum}")
	public void deleteStudCtrl(@PathVariable(value="snum")int sno)
	{
		studentService.deleteStudService(sno);
	}
}

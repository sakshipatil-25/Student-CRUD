package org.javapatil.sakshiproject.service;

import java.util.List;

import org.javapatil.sakshiproject.model.StudentForm;

public interface StudentService {
	List<StudentForm> getStudListService();
	StudentForm getStudBySnoService(int sno);
	void insertStudService(StudentForm studentForm);
	void updateStudService(StudentForm studentForm);
	void deleteStudService(int sno);
}

package org.javapatil.sakshiproject.dao;

import java.util.List;

import org.javapatil.sakshiproject.model.StudentForm;

public interface StudentDao {
	List<StudentForm> getStudList();
	StudentForm getStudBySno(int sno);
	void insertStud(StudentForm studentForm);
	void updateStud(StudentForm studentForm);
	void deleteStud(int sno);
}

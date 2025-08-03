package org.javapatil.sakshiproject.service.impl;

import java.util.List;

import org.javapatil.sakshiproject.dao.StudentDao;
import org.javapatil.sakshiproject.model.StudentForm;
import org.javapatil.sakshiproject.service.StudentService;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {
	private StudentDao studentDao;

	@Override
	public List<StudentForm> getStudListService() {
		List<StudentForm>studList=studentDao.getStudList();
		return studList;
	}

	@Override
	public StudentForm getStudBySnoService(int sno) {
		StudentForm studentForm=studentDao.getStudBySno(sno);
		return studentForm;
	}

	@Override
	public void insertStudService(StudentForm studentForm) {
		studentDao.insertStud(studentForm);
	}

	@Override
	public void updateStudService(StudentForm studentForm) {
		studentDao.updateStud(studentForm);
		
	}

	@Override
	public void deleteStudService(int sno) {
		studentDao.deleteStud(sno);
		
	}

}

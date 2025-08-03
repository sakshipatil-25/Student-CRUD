package org.javapatil.sakshiproject.dao.impl;

import java.util.List;

import org.javapatil.sakshiproject.dao.StudentDao;
import org.javapatil.sakshiproject.extractor.StudentExtractor;
import org.javapatil.sakshiproject.extractor.StudentListExtractor;
import org.javapatil.sakshiproject.model.StudentForm;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class StudentDaoImpl implements StudentDao{
	private JdbcTemplate jdbcTemplate;
	private StudentListExtractor studentListExtractor;
	private StudentExtractor studentExtractor ;
	
	@Override
	public List<StudentForm> getStudList() {
		List<StudentForm>studList=jdbcTemplate.query("select * from Student order by sno", studentListExtractor::extractData);
		return studList;
	}

	@Override
	public StudentForm getStudBySno(int sno) {
		StudentForm studentForm=jdbcTemplate.query("Select * From student where sno=" + sno, studentExtractor::extractData);
		return studentForm;
	}

	@Override
	public void insertStud(StudentForm studentForm) {
		String query="Insert into student values(" + studentForm.getSno() + "," + studentForm.getAge() + ",'" + studentForm.getSname() + "')";
		jdbcTemplate.update(query);
	}

	@Override
	public void updateStud(StudentForm studentForm) {
		String query="Update student set sname='" + studentForm.getSname() + "',age=" + studentForm.getAge() + " where sno=" + studentForm.getSno();
		jdbcTemplate.update(query);
	}

	@Override
	public void deleteStud(int sno) {
		String query="Delete from student where sno=" +sno;
		jdbcTemplate.update(query);
		
	}



}

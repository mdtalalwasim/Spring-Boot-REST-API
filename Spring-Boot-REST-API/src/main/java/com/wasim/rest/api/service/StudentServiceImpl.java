package com.wasim.rest.api.service;

import java.util.List;

import com.wasim.rest.api.exception.StudentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wasim.rest.api.entity.Student;
import com.wasim.rest.api.repository.StudentRepository;
@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public Student createStudent(Student student) {
			
		return studentRepository.save(student);
	}

	@Override
	public List<Student> getAllStudent() {
		
		return studentRepository.findAll();
	}

	@Override
	public Student getStudentById(long id){
		if(!studentRepository.existsById(id)){
			throw new StudentNotFoundException(id);
		}
		return studentRepository.getStudentById(id);
	}

	@Override
	public Student updateStudent(long id, Student student) {
		student.setId(id);
		return studentRepository.save(student);
	}

	@Override
	public void deleteStudent(long id) {
		
		studentRepository.deleteById(id);
	}

}

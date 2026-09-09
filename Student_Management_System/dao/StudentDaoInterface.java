package dao;

import model.student;

public interface StudentDaoInterface {

	public boolean inserStudent(student s);
	public boolean delete(int roll);
	public boolean update(int roll, String update, int ch,student s );
	public void showAllStudent();
	public boolean showStudentById(int roll);
	
	
}

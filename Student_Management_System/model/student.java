package model;

public class student {

	private int rollno;
	private String name;
	private String collegeNmae;
	private String city;
	private double percentage;
	
	
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCollegeNmae() {
		return collegeNmae;
	}
	public void setCollegeNmae(String collegeNmae) {
		this.collegeNmae = collegeNmae;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
	
	public student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public student(String name, String collegeNmae, String city, double percentage) {
		super();
		this.name = name;
		this.collegeNmae = collegeNmae;
		this.city = city;
		this.percentage = percentage;
	}
	
	
	
	@Override
	public String toString() {
		return "student [rollno=" + rollno + ", name=" + name + ", collegeNmae=" + collegeNmae + ", city=" + city
				+ ", percentage=" + percentage + "]";
	}
	
	
	
	
	
	
	
	
	
}

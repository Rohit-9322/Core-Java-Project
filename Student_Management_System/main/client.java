package main;

import java.util.Scanner;

import dao.StudentDao;
import dao.StudentDaoInterface;
import model.student;

public class client {

	public static void main(String[] args) {

		StudentDaoInterface dao = new StudentDao();
		
		System.out.println("Welcome Student Management System ");
		Scanner sc = new Scanner(System.in);
		

		while (true) {
			System.out.println("\n1.Add Student" + "\n2.Show All Student" + "\n3. Get Student based on roll no"
					+ "\n4.Delete Student" + "\n5.Update Student" + "\n6.Exit");
			
			System.out.print("Enter Choise :- ");
			int ch = sc.nextInt();
			
			switch (ch) {
			case 1: 
				System.out.println("Add Student");
				System.out.println();
				
				System.out.print("Enter Student Name :-");
				String name = sc.next();
				
				System.out.print("Enter Student College Name :- ");
				String collegeName = sc.next();
				
				System.out.print("Enter City :- ");
				String city = sc.next();
				
				System.out.print("Enter Percentage :- ");
				double percentage = sc.nextDouble();
				
				student st = new student(name,collegeName,city,percentage);
				boolean ans = dao.inserStudent(st);
				if (ans) {
					System.out.println("Record Insert Succefully");
				}
				else {
					System.out.println("Something Went Wrong !");
				}
				
				break;
				
			case 2 :
				System.out.println("Show All Student");
				dao.showAllStudent();
				
				break;
				
			case 3:
				System.out.println(" Get Student based on roll no");
				System.out.print("Enter RollNo ");
				int roll = sc.nextInt();
				boolean f =dao.showStudentById(roll);
				if (!f) {
					System.out.println("Student with this id is not avalible in our system !");
				}
				break;
				
			case 4:
				System.out.println("Delete Student");
				System.out.println("Enter roll with student delete ");
				int rollno = sc.nextInt();
			     boolean b = dao.delete(rollno);
			     if (b == true) {
					System.out.println("Record delete succesufully ");
				}
			     else {
			    	 System.out.println("Student with this id is not avalible in our system !");
			     }
				break;
				
			case 5:

			    System.out.println("Update Student");

			    System.out.println("\n1. Update Name"
			            + "\n2. Update College Name"
			            + "\n3. Update City"
			            + "\n4. Update Percentage");

			    System.out.print("Enter Your Choice :- ");
			    int choice = sc.nextInt();

			    switch (choice) {

			    case 1: {
			        System.out.print("Enter RollNo :- ");
			        int rnum = sc.nextInt();

			        System.out.print("Enter New Name :- ");
			        String newName = sc.next();

			        student std = new student();
			        std.setName(newName);

			        boolean flag = dao.update(rnum, newName, choice, std);

			        if (flag) {
			            System.out.println("Name updated successfully!");
			        } else {
			            System.out.println("Student not found!");
			        }

			        break;
			    }

			    case 2: {
			        System.out.print("Enter RollNo :- ");
			        int rnum = sc.nextInt();

			        System.out.print("Enter New College Name :- ");
			        String newCollegeName = sc.next();

			        student std = new student();
			        std.setCollegeNmae(newCollegeName);

			        boolean flag = dao.update(rnum, newCollegeName, choice, std);

			        if (flag) {
			            System.out.println("College Name updated successfully!");
			        } else {
			            System.out.println("Student not found!");
			        }

			        break;
			    }

			    case 3: {
			        System.out.print("Enter RollNo :- ");
			        int rnum = sc.nextInt();

			        System.out.print("Enter New City :- ");
			        String newCity = sc.next();

			        student std = new student();
			        std.setCity(newCity);

			        boolean flag = dao.update(rnum, newCity, choice, std);

			        if (flag) {
			            System.out.println("City updated successfully!");
			        } else {
			            System.out.println("Student not found!");
			        }

			        break;
			    }

			    case 4: {
			        System.out.print("Enter RollNo :- ");
			        int rnum = sc.nextInt();

			        System.out.print("Enter New Percentage :- ");
			        double newPercentage = sc.nextDouble();

			        student std = new student();
			        std.setPercentage(newPercentage);

			        boolean flag = dao.update(
			                rnum,
			                String.valueOf(newPercentage),
			                choice,
			                std
			        );

			        if (flag) {
			            System.out.println("Percentage updated successfully!");
			        } else {
			            System.out.println("Student not found!");
			        }

			        break;
			    }

			    default:
			        System.out.println("Wrong Choice! Please select correct option.");
			    }

			    break;
				
			case 6 :
				System.out.println("thank you for using SMA");
				System.exit(0);
				break;
				
			default:
				System.err.println("Plese enter Valid Choice ..");
			}
		}

	}

}

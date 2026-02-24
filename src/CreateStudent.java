import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
import java.io.IOException;

public class CreateStudent implements IStudent{
	
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
	private ArrayList<Student> students;
	
	
	public CreateStudent(ArrayList<Student> students) {
		this.students = students;
		
	}
	
	
	@Override
	public  void createStudent() throws IOException {
		
		int totalStudents = 0;
		boolean valid = false;
		
		while(!valid) {
			try {
				System.out.println("Total No. of students(0 to go back): ");
				totalStudents = Integer.parseInt(br.readLine());
				
				if(totalStudents == 0) {
					System.out.println("Create cancelled  , Returning to main menu.");
					return;
					
				}
				if(totalStudents <= 0) {
					throw new NumberFormatException();
					
					
				}
				valid = true;
			} catch(NumberFormatException e) {
				System.out.println("Invalid number! please enter a number. ");
			}
		}
		
		for (int i = 0; i < totalStudents; i++) {
			System.out.println("Enter detils for students " +  (i+1) + ":");
		
			Student s = new Student();
			
			valid = false;
			while(!valid) {
			try {
			System.out.println("Enter Roll No: ");
			s.setRollNo(Integer.parseInt(br.readLine()));
		    valid = true;
			} catch(NumberFormatException e){
				System.out.println("Invalid Roll No! Please enter a number");
			}
			}
			
			valid = false;
			while(!valid) {
			try {
			System.out.println("Enter Name: ");
			s.setName(br.readLine());
			valid =true;
			}catch(Exception e) {
				System.out.println("Invalid input! Please enter a valid name.");
			}
			}
			
			valid = false;
			while(!valid) {
			try {
			System.out.println("Enter Father's Name: ");
			s.setFName(br.readLine());
			valid = true;
			
			}catch(Exception e) {
				System.out.println("Invalid input! Please enter a valid name.");
			}
			}
			
			valid = false;
			while(!valid) {
			try {
			System.out.println("Enter Contact No: ");
			s.setContactNo(Long.parseLong(br.readLine()));
			valid = true;
			}catch(NumberFormatException e) {
				System.out.println("Invalid Contact No! Please enter a valid number.");
			}
			}
			
			
			valid = false;
			while(!valid) {
			try {
			System.out.println("Enter City: ");
			s.setCity(br.readLine());
			valid = true;
			}catch(Exception e){
				System.out.println("Invalid input! Please enter a valid city.");
			}
			}
			
			valid = false;
			while(!valid) {
			try {
			System.out.println("Enter Pin Code: ");
			s.setPinCode(Integer.parseInt(br.readLine()));
			valid = true;
			}catch(NumberFormatException e) {
				System.out.println("Invalid PIN Code! Please enter a valid number");
			}
			}
			try {
			
			students.add(s);
			System.out.println("Student Added Successfully ");
			
		

			
		} catch (NumberFormatException e) {
			System.out.println("Invalid input! Please enter correctly. ");
		}
		
	}
	}
	@Override
	 public void displayStudent() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }
	            
	  System.out.println("\n----- Student List -----");
	        for (Student s : students) {  
	        	System.out.println("---------------");
	        	System.out.println("Roll No: " + s.getrollNo());
	        	System.out.println("Name: " + s.getname());
	        	System.out.println("Father's Name: " + s.getfName());
	        	System.out.println("Contact: " + s.contactNo());
	        	System.out.println("City: " + s.getcity());
	        	System.out.println("PIN Code: " + s.getpinCode());
	        	
	        }
	        
	        	
	        }
	
	
	

}

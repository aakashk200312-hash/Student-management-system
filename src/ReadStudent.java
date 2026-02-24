import java.io.IOException;
import java.util.*;
import java.io.InputStreamReader;
import java.io.BufferedReader;

public class ReadStudent implements IReadStudent {
	
	private ArrayList<Student> students;
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	 
	public ReadStudent(ArrayList<Student> students) {
		this.students = students;
	}

    
    @Override
	 public void displayStudent() throws IOException {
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
		        
		        System.out.println("Press 0 to go back to main menu.");

	

	
	
	
    }

}

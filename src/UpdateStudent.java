import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.io.IOException;

public class UpdateStudent implements IUpdateStudent {
	
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	 ArrayList<Student> students;
	
	public UpdateStudent(ArrayList<Student> students) {
        this.students = students;
    }

    public void updateStudent() {
        UpdateStudent();
    }
	
	
	
	public void UpdateStudent() {
		
		
		while(true) {
	
		try {
			System.out.println("Enter student Roll No to update(0 to go back): ");
			int rollNo = Integer.parseInt(br.readLine());
			
			if (rollNo ==0) {
				System.out.println("Updated cancelled. Returnig to main menu.");
				return;
			}
			
			
			Student foundStudent = null;
			
			for (Student s : students) {
				if (s.getrollNo() == rollNo) {
					foundStudent = s;
					break;
				}
			}
			
			if (foundStudent == null) {
				System.out.println("Student not found! Try again.");
				continue;
			}
			
			    	 
			    	System.out.println("---------------");
		        	System.out.println("Enter 1 - Name: ");
		        	System.out.println("Enter 2 - Father's Name: ");
		        	System.out.println("Enter 3 - Contact NO.: ");
		        	System.out.println("Enter 4 - City: ");
		        	System.out.println("Enter 5 - PIN Code: " );
		        	System.out.println("Enter 6 - EXIT! ");
		        	
		        
			    	
			    	System.out.println("Enter your choice: ");
			    	int choice = Integer.parseInt(br.readLine());
			    	
			    	switch (choice) {
			    		
			    	case 1:
			    		System.out.println("Enter new Name: ");
			    		foundStudent.setName(br.readLine());
			    		System.out.println("Name updated successfully");
			    		return;
			    		
			    	case 2:
			    		System.out.println("Enter new Father's Name: ");
			    		foundStudent.setFName(br.readLine());
			    		System.out.println("Father's Name updated successfully");
			    		return;
			    		
			    	case 3:
			    		while(true) {
			    		System.out.println("Enter new Contact NO.: ");
			    		try {
			    		foundStudent.setContactNo(Long.parseLong(br.readLine()));
			    		System.out.println("Contact No. updated successfully");
			    		return;
			    		}catch (NumberFormatException e) {
			    			System.out.println("Invalid Contact No! Numbers only.");
			    		}
			    		}
			    		
			    	case 4:
			    		System.out.println("Enter new City Name: ");
			    		foundStudent.setCity(br.readLine());
			    		System.out.println("City Name updated successfully");
			    		return;
			    		
			    	case 5:
			    		while(true) {
			    		System.out.println("Enter new PIN Code: ");
			    		try {
			    		foundStudent.setPinCode(Integer.parseInt(br.readLine()));
			    		System.out.println("PIN Code updated successfully");
			    		return;
			    		}catch (NumberFormatException e) {
			    			System.out.println("invalid PIN Code! Numbers only.");
			    		}
			    		}
			    		
			    		
			    	case 6:
			    		System.out.println("Thanks for visit. ");
			    		return;
			    		
			    		default:
			    			System.out.println("invalid Choice!");

			    	}
			
			 
		}catch(NumberFormatException e){
			System.out.println("Invalid input! Please enter numbers only.");

		} catch (IOException e) {
			System.out.println("Input error! Please try again.");
     }

	 }
   }
}
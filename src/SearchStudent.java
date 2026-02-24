import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SearchStudent {
	private ArrayList<Student> students;
	
	public SearchStudent(ArrayList<Student> students) {
		this.students = students;
		
	}
	
	public void searchByRollNo() {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter Roll no to search: ");
			int rollNo = Integer.parseInt(br.readLine());
			
			boolean found = false;
			for (Student s : students) {
				if(s.getrollNo() == rollNo) {
					System.out.println("-----Student Found-----");
					System.out.println("Roll No: " + s.getrollNo());
		        	System.out.println("Name: " + s.getname());
		        	System.out.println("Father's Name: " + s.getfName());
		        	System.out.println("Contact: " + s.contactNo());
		        	System.out.println("City: " + s.getcity());
		        	System.out.println("PIN Code: " + s.getpinCode());
		        	found = true;
		        	break;
		        	
				}
			}
			
			if(!found) {
				System.out.println("Student not found ");
			}
		} catch (Exception e) {
			System.out.println("Error: Invalid input. ");
		}
	}

}

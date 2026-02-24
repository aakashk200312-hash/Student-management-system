import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


public class DeleteStudent implements IDelete {

	private ArrayList<Student> students;
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
	public DeleteStudent(ArrayList<Student> students) {
		this.students = students;
		
	}

	@Override
	public void deleteStudent() {
		if(students.isEmpty()){
			System.out.println("No students to delete.");
			return;
			
		}
		try {
			System.out.println("Enter Roll No of student to delete(0 to go back: ");
			int rollNo = Integer.parseInt(br.readLine());
			
			if (rollNo == 0) {
				System.out.println("Delete cancelled. Returning to main menu.");
			    return;
				
			}
			
			
			boolean found = false;
			for (int i = 0; i < students.size() ; i++) {
				if(students.get(i).getrollNo() == rollNo) {
					students.remove(i);
					System.out.println("Student with Roll No " + rollNo + " delete successfully.");
					found = true;
					break;
					
					
				}
			}
			if(!found) {
				System.out.println("Student with Roll No " + rollNo  + " not found. ");
			}
			
		
	} catch(NumberFormatException | IOException e) {
		System.out.println("Enter valid roll number.  ");
	}

}
}



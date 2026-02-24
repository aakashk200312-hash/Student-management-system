import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;

public class StudentChoice {
	
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	ArrayList<Student> students = new ArrayList<>();
	
	public void showChoice() throws IOException {
		while(true) {
		System.out.println("-----Student Management System-----");
		System.out.println("Enter 1: Create Student ");
		System.out.println("Enter 2: Read Student ");
		System.out.println("Enter 3: Update Student ");
		System.out.println("Enter 4: Delete Student ");
		System.out.println("Enter 5: Search Student ");
		System.out.println("Enter 6: EXIT ");
		System.out.println("Enter your choice: ");
		
		 int choice =  Integer.parseInt(br.readLine());
		 
		  switch (choice) {
          case 1:
              CreateStudent create = new CreateStudent(students);
              create.createStudent();
              break;
          case 2:
              ReadStudent read = new ReadStudent(students);
              read.displayStudent();
              break;
              
          case 3:
        	  UpdateStudent update = new UpdateStudent(students);
        	  update.updateStudent();
        	  break;
        	  
          case 4:
          DeleteStudent delete = new DeleteStudent(students);
          delete.deleteStudent();
          break;
          
          case 5:
          SearchStudent search = new SearchStudent(students);
          search.searchByRollNo();
          break;
     	  
          
          case 6:
        	  System.out.println("Thanks for Visit. ");
        	  System.exit(0);
        	  break;
        	  
          default:
        	  System.out.println("Invalid Choice! Please try again.");
        		  
              
		 
		 
	}

}
	}

}

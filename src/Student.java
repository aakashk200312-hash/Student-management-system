
public class Student {

	private int rollNo;
	private String name;
	private String fName;
	private long contactNo;
	private String city;
	private int pinCode;


public Student (int rollNo,String name, String fName, long contactNo, String city, int pinCode ) {
	this.rollNo = rollNo;
	this.name = name;
	this.fName = fName;
	this.contactNo = contactNo;
	this.city = city;
	this.pinCode = pinCode;
	
}


public Student() {
	super();
	// TODO Auto-generated constructor stub
}


// Getter
public int getrollNo(){
	return rollNo;
}
 
public String getname(){
	return name;
}
public String getfName() {
	return fName;
}
public long contactNo() {
	return contactNo;
}
public String getcity() {
	return city;
}
public int getpinCode() {
	return pinCode;
	
}
//Setter

public void setRollNo(int rollNo) {
	this.rollNo = rollNo;
}

public void setName(String name) {
    this.name = name;
}

public void setFName(String fName) {
	this.fName = fName;
}

public void setContactNo(long contactNo) {
	this.contactNo = contactNo;
}

public void setCity(String city) {
	this.city = city;
}

public void setPinCode(int pinCode) {
	this.pinCode = pinCode;	
}
}




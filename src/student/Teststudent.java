package student;

public class Teststudent {
	 public static void main(String[] args){
	        Student student1=new Student(1,"Addy","CSEAI",'C');//parameterized constructor
	        Student student2=new Student();//default constructor
	        Student student3=new Student(student1);
	        regularStudent rs = new regularStudent(1,"Mayan","cse-ai",'c',80,"H-506");
//	        rs.displayInfo();
//	        rs.payfee();
	        onlineStudent os = new onlineStudent(2,"Chirag","CSE-AI",'C',"Java","15000");
	        os.payfee();
	        os.displayInfo();
	        
	        
	        
//	        Student.collegeName="IIT GUWAHATI"
//	        student1.Department="AI";
//	        
//	        student1.RollNo=1;
//	        student1.Section='C';
//	        student1.displayInfo();
//	        student1.playing();
//	        student1.studying(6);
//	        student2.displayInfo();
//	        student2.studying(9);
//	        student3.displayInfo();
	        
	    }
}
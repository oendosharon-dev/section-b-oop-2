import java.util.Scanner;

//Part i) StudentRecord Class
class StudentRecord {
    //Fields
    private String studentID;
    private String name;
    private String course;

    //Constructor to initialize fields
    public StudentRecord(String studentID, String name, String course) {
      this.studentID = studentID;
      this.name = name;
      this.course = course;
    }
    //Method to display student details
public void displayInfo() {
  System.out.println("Student Details:");
  System.out.println("ID: " + studentID);
  System.out.println("Name: " + name);
  System.out.println("Course: " + course);
 }
}
//Part ii) StudentApp class
public class StudentApp {
  public static void main(String[] args) {
    Scanner scanner = new scanner(System.in);

  //Prompt user for input
  System.out.print("Enter Student ID: ");
  String id = scanner.nextLine();

  System.out.print("Enter Name: ");
  String name = scanner .nextLine();

  System.out.print("Enter Course: ");
  String course = scanner .nextLine();

  //CreatevStudentRecord object
  StudentRecord student = new StudentRecord(id, name, course);

  //Display student details
  student.displayInfo();

  scanner.close();
  }
}  

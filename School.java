
import java.util.*;
public class School {
    private static Student[] students = new Student [10];
    
    private static int studentCount = 0;

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Adding Students");
        addStudent(1, "Alice", "3rd");
        addStudent(2, "Bob", "5th");
        addStudent(3, "Washi", "10th");
        displayStudents();

        System.out.println("Updating Bob's grade");
        updateGrade(2, "4th");
        displayStudents();

        System.out.println("Delete student");
        deleteStudent(1);
        displayStudents();

        scanner.close();
    }
    private static void displayStudents() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'displayStudents'");
    }
    private static void updateGrade(int i, String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateGrade'");
    }
    public static void addStudent(int id, String name, String grade ){
        if (studentCount < students.length){
            students[studentCount] = new Student(id, name, grade);
            studentCount++;
            System.out.println("Added student " + name);
        }
        else {
            System.out.println("School is full");
        }
    }
    public static void deleteStudent(int id){
        int indexToDelete = -1;
        for (int i=0; i<studentCount; i++){
            if (students[i].getId() == id){
                break;
            }
        }
        if (indexToDelete != -1){
            for(int i = indexToDelete; i <studentCount -1; i++){
                students[i]=students[i+1];
            }
            students[studentCount -1] = null;
            studentCount--;
            System.out.println("Deleted student with ID: " + id);
        }
        else{
            System.out.println("Error: Student with ID " + id + " not found.");
        }
    }
}

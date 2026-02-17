import java.util.ArrayList;
import java.util.Scanner;
class Student 
{
    String name;
    int marks;
    
    Student(String name, int marks)
    {
        this.name = name;
        this.marks = marks;
    }
}
public class StudentGradeTracker 
{
    public static void main(String args[])
    {
        Scanner Sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students:");
        int n = Sc.nextInt();
        Sc.nextLine();
        for(int i =0; i<n; i++)
        {
            System.out.println("\nEnter details of student "+ (i+1));
            System.out.print("Name:");
            String name = Sc.nextLine();

            System.out.print("Marks:");
            int marks = Sc.nextInt();
            Sc.nextLine();

            students.add(new Student(name,marks));
        }
        int total = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;

        for(Student s : students)
        {
            total += s.marks;
            if(s.marks > highest)
                highest = s.marks;

            if(s.marks < lowest)
               lowest = s.marks;
        }
        double average = (double) total / students.size();

        // Summary Report
        System.out.println("\n===== Summary Report =====");
        for(Student s : students)
        {
            System.out.println("Name:" + s.name + ", Marks:" + s.marks);
        }
        System.out.println("---------------------------");
        System.out.println("Agerage Marks:" + average);
        System.out.println("Highest marks:" +highest);
        System.out.println("Lowest Marks:" + lowest);    
    }
}
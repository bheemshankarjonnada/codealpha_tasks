import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class Main {

    public static void main(String[] Args) {
        ArrayList<String> StudentName = new ArrayList<>();
        ArrayList<Integer> StudentGrade = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter No.of Students : ");
        int number = scanner.nextInt();
        scanner.nextLine();

        //Input student Grade
        for (int i = 0; i < number; i++) {
            System.out.print("Enter Student Name : ");
            String Name = scanner.nextLine();
            StudentName.add(Name);
            System.out.print("Enter " + Name + " Marks : ");
            int Grade;
            Grade = scanner.nextInt();
            StudentGrade.add(Grade);
            System.out.println("Marks Successfully Added");
            scanner.nextLine();
        }
        //Student Summary
        System.out.println("***** STUDENT SUMMARY ****");
        for (int i = 0; i < StudentName.size(); i++) {
            System.out.println(StudentName.get(i) + " : " + StudentGrade.get(i));
        }
        double sum = 0;
        for (int Marks : StudentGrade) {
            sum += Marks;
        }
        double average = sum/number;

        //calculating highest
        int Highest = Collections.max(StudentGrade);
        //calculating lowest
        int Lowest = Collections.min(StudentGrade);
        System.out.println("Highest Grade " + Highest);
        System.out.println("Lowest Grade " + Lowest);
        System.out.println("Average Grade " + average);
        scanner.close();
    }
}
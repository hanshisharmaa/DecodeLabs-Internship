import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of subjects: ");
        int subjects = sc.nextInt();
        int totalMarks = 0;
        for(int i =1; i <= subjects; i++ ){
            System.out.println("Enter marks for Subject " + i + ": ");
            int marks = sc.nextInt();
            totalMarks += marks;
        }
        double percentage = (double) totalMarks / subjects;
        String Grade;
        if(percentage>=90){
            Grade = "A+";
        }
        else if(percentage>=80){
            Grade = "A";
        }
        else if(percentage>=70){
            Grade = "B";
        }
        else if(percentage>=60){
            Grade = "C";
        }
        else if(percentage>=50){
            Grade = "D";
        }else{
            Grade = "F";
        }
        System.out.println("\n-----Results-----");
        System.out.println("Total Marks = " + totalMarks);
        System.out.println("Average Percentage = " + percentage + "%");
        System.out.println("GRADE = " + Grade);
        sc.close();

    }
    
}

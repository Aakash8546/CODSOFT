import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner obj= new Scanner(System.in);
        System.out.println("enter num of subjects");
        int s= obj.nextInt();
        int total=0;
        for (int i = 1; i < s; i++) {
            System.out.println("enter marks of subject" + i );
            total= total + obj.nextInt();

        }
        double avg= (double) total/s;
        String rank;
        if (avg >=90)
        rank="A";
        else if (avg >=80)
        rank="B";
        else if (avg>=70)
        rank= "c";
        else if (avg>=60)
        rank= "D";
        else
        rank= "F";  

        System.out.print("Total Marks:"+ total);
        System.out.println("Average :"+ avg +"%");
        System.out.println("Grade:"+rank);
    }
    
}

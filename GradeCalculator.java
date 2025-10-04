import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] arg)
    {
        int Total;
        float Avg ;
        Scanner input = new Scanner(System.in);

        System.out.println("Enter The Number Of Subject :");
        int s = input.nextInt();
        Total = 0 ;
        System.out.println("Enter The Marks Obtain in " +s+" Subject Respectively " );

        for(int i = 0 ; i < s ; i++)
        {
            int Marks = input.nextInt();
            Total = Total + Marks ;
        }
 
        System.out.println("The Total Marks of Student is :" +Total);
        Avg = Total / s ;
        System.out.println("The Avarage Marks of Student is : " +Avg);
        
        if(80 <= Avg && 100 >= Avg){
            System.out.println("Student Get 'A' Grade ");
        }else if(50 <= Avg && 79 >= Avg){
            System.out.println("Student Get 'B' Grade ");
        }else if(35 <= Avg && 49 >= Avg){
            System.out.println("Student Get 'C' Grade ");
        }else{
            System.out.println("Student Get Fail in Exam ");
        }

    }
}

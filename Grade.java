import java.util.Scanner;
public class Grade{
    public void calculatorG(){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter number of subjects:");
        int n=scanner.nextInt();
        int[] marks=new int[n];
        int total=0;
        for(int i=0;i<n;i++){
            System.out.print("Enter marks for subject "+(i+1)+":");
            marks[i]=scanner.nextInt();
            total=total+marks[i];
        }
        double average=total/(double)n;
        char grade;
        if(average>=80){
            grade='A';}
        else if(average>=60){
            grade='B';}
        else if(average>=40){grade='C';}
        else{
            grade='F';}
        System.out.println("Total Marks="+total);
        System.out.println("Average="+average);
        System.out.println("Grade="+grade);
          scanner.close();
    }
}
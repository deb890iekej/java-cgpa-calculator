import java.util.Scanner;
class cgpa{
    public static void main(String[]args){
        System.out.println("CGPA Calculator");
        System.out.println("ENTER MARKS 1");
        Scanner sc= new Scanner(System.in);
        int a =sc.nextInt();
        System.out.println("ENTER MARKS 2");
        int b =sc.nextInt();
        System.out.println("ENTER MARKS 3");
        int c =sc.nextInt();

        int d=a+b+c;
        int e=d/3;
        System.out.println("The total percentile is "+e+"%");
        float f= e/9.5f;
        System.out.println("The total cgpa of the student is 8"+f);



    }

}
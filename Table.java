import java.util.Scanner;

public class Table
{
     public  static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter A Number: ");
        int num = scanner.nextInt();
        for(int i=1; i<=10;i++)
        {
            int mult = num * i;
            System.out.println(num+" X "+i+" = "+mult);
        }
    }

}
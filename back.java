import java.util.Scanner;

public class back
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int num = scanner.nextInt();
        int b;
        int c = 1;
        int rev = 0;
        int a =0;
        while (c!=0)
        {
            b=num%10;
            rev = rev*10+b;
            c= num/10;
            num=c;
            a++;

        }
        System.out.println("It has "+a+" digits.");
        System.out.println(rev);
    }
}

//763
//b =3;
//rev = 3;
//c = 76
//num = 76
//b = 6
//rev = 36
//c = 7
//num = 7
//b = 7
//rev = 367
//c = 0
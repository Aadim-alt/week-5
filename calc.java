import java.util.Scanner;

public class calc
{
    static double result;
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        

        boolean validOperation = true;

        while(validOperation)
        {
        System.out.print("Enter the first Number: ");
        double a = scanner.nextInt();

        System.out.println("Enter '+' For addition, '-' For Subtraction, '*' for Multiplication, '/' for Division.");
        char Case = scanner.next().charAt(0);

        System.out.print("Enter the second Number: ");
        double b = scanner.nextInt();
        
            switch(Case)
        {
            case '+' -> result = a+b;
            case '-' -> result = a-b;
            case '*' -> result = a*b;
            case '/' ->{
                if(b == 0){
                    System.out.println("Cannot divide by zero");
                    validOperation = false;
                }
                else{
                    result = a/b;
                }
            }
            default -> {
                System.out.println("Enter a valid operator.");
                
            }
        }
        System.out.println(result);
        System.out.println("1 to continue 2 to Stop: ");
        int con = scanner.nextInt();
        if(con == 2){
            validOperation = false;

        }
    }
    System.out.println("Thank You For using our Calculator.");
        
        

        scanner.close();
    }
}
import java.util.Scanner;

public class Main
{
    public static double f(double a)
    {
        return 3*a*a-5*a+6;
    }
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        double precision=0.001;
        boolean isValid = true;
        while(isValid)
        {
            System.out.print("\nEnter first variable: ");
            double a = in.nextDouble();
            System.out.print("\nEnter Second Variable: ");
            double b= in.nextDouble();
            if(f(a)<precision && f(b)>precision)
            {
                System.out.println("Initial variables (" + a + "," + b + ")\n");
                double c=(a+b)/2;
                while(f(c)>precision || f(c)<precision)
                {
                    isValid = false;
                    System.out.println("f("+c+")= "+f(c));
                    if(f(c)>precision)
                    {
                        b=c;
                    }
                    else
                    {
                        a=c;
                    }
                    c=(a+b)/2;
                    System.out.println("Changed variables (" + a + "," + b + ")\n");
                }
                System.out.printf("f(%f)= %.5f",c,f(c));
                System.out.println("\nThe approximate answer is " + c);
            }
            else
            {
                System.out.println("f("+a+")= "+f(a)+"\nf("+b+")= "+f(b)+"\nInitial Guess (" + a + "," + b + ") is not valid");
                System.out.println("Try Again");
            }
        }
    }
}
import java.util.Scanner;
public class Practice2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name : ");
        String name = sc.nextLine();

        System.out.print("Enter the age: ");
        int age = sc.nextInt();

        System.out.print("Enter daily Hours: ");
        double daily = sc.nextDouble();

        System.out.printf("Name :  %s , Age:  %d , Daily Hours : %.1f%n ", name,age,daily);
    }
}

import java.util.Scanner;
public class Practice2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word to check the length ");
        String line = sc.nextLine();
        
        String cut = line.trim();
        int len = cut.length();
        System.out.printf("the length of %s is %d ",cut,len);
        System.out.println(" ");

        switch (len) {
            case 3:
                System.out.println("Short");
                break;
            case 4,5,6:
                System.out.println("medium");
                break;
            case 7:
                System.out.println("long");
                
                break;
        
            default:
                break;
        }
        sc.close();


    }
}

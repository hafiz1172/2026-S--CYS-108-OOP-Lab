import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        byte taxPercent = 17;
        long maxStockLimit = 100_000L;
        float discountRate = 0.10f;
        char currencySymbol = '$';
        boolean isMember = true;

        System.out.print("Enter item name: ");
        String itemName = sc.nextLine();

        System.out.print("Enter unit price: ");
        double unitPrice = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double subtotal = unitPrice * quantity;
        double discountAmount = isMember ? subtotal * discountRate : 0.0 ;
        double afterDiscount = subtotal - discountAmount;
        double totalWithTax =afterDiscount + (afterDiscount * taxPercent / 100.0 );
        

        System.out.print("---Bill Summary ---");
        System.out.printf("Item: %S | Qty: %d | Stock Cap: %d%n" , itemName,quantity,maxStockLimit);
        System.out.printf("Subtotal: %c%.2f%n",currencySymbol,subtotal);
        System.out.printf("Discount: %c%.2f%n", currencySymbol, discountAmount);
        System.out.printf("Total (incl. %d%% tax : %c%.2f%n" , taxPercent,currencySymbol,totalWithTax);

        sc.close();
    }
}

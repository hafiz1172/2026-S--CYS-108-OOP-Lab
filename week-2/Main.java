import java.util.Scanner;
public class Main
{
    public static void main(String[] args )
    {
        Scanner sc = new Scanner(System.in);
        String[] items = {"Wireless Earbuds", "Fast Charger" , "USB Cable", "Smart Watch"};
        int[] stock = {12,4,0,7};

        System.out.print("Search item Keyword : ");
        String query = sc.nextLine().trim().toLowerCase();
        
        System.out.print("Select view mode (1 = all , 2 = Low/Out of Stock) : ");
        int mode = sc.nextInt();

        switch (mode) {
            case 1:
            case 2:
                break;
        
            default:
                System.out.println("Invalid mode , defaulting to 1.");
                mode = 1;
        }
        boolean foundAny = false;
        for (int i = 0 ; i< items.length; i++)
            {
                String lowerName = items[i].toLowerCase();
                boolean matchesQuery = query.isEmpty() || lowerName.contains(query);

                if(!matchesQuery)
                    {
                        continue;
                    }
                if (mode == 2 && stock[i] >= 5)
                    {
                        continue;
                    }
                String state;
                if (stock[i]==0) {
                    state = "Out of Stock";

                    
                }
                else if (stock[i]<5) {
                    state = "Low Stock";
                    
                }
                else{
                    state = "In Stock";

                }
                System.out.printf("%-18s | Qty : %2d | Status: %s%n", items[i],state);
                foundAny= true;

            }
            if (!foundAny){
                System.out.println("No matching item found.");

            }
            sc.close();
    }
}

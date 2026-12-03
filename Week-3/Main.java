// class CeilingTile
// {
//     String designName;
//     int price;

//     void printInfo()
//     {
//         System.out.println("Design: "+ designName+" | Price : "+ price);
//     }
// }

// public class Main
// {
//     public static void main(String[] args) {
//         CeilingTile t1 = new CeilingTile();
//         t1.designName = "White Tile" ; 
//         t1.price = 85;
//         CeilingTile t2 = new CeilingTile();
//         t2.designName = "Dry Tile";
//         t2.price = 95;

//         t1.printInfo();
//         t2.printInfo();
//     }
// }

class GypsumBag 
{
    private String batchCode;
    private int weightKg;

    public void setInitialData(String code , int weight)
    {
        batchCode = code;
        weightKg = weight;
    }
    public void printBag()
    {
        System.out.println("Batch : "+ batchCode + " | weight : " + weightKg);
    }

}
public class Main {

    public static void main(String[] args)
    {
        GypsumBag g1 = new GypsumBag();
        g1.setInitialData("PKV-01",40);
        g1.printBag();
    }
}

































// class Product
// {
//     String name ;
//     double price;

//     void info(){
//         System.out.println("Name  : "+ name + " | Price : " + price);
//     }
// }

// public class Practice {

//     public static void main(String[] args) {
//         Product p1 = new Product();
//         Product p2 = new Product();
//         p1.name = "Bori";
//         p1.price = 750;

//         p2.name = "tile";
//         p2.price = 85;

//         p1.info();
//         p2.info();
//     }
// }

/////practice 2 /////
class Product
{
    private String name;
    private double price;

    void setproduct(String naam , double rs)
    {
         name = naam;
         price = rs;
    }
    void printkro(){
        System.out.println("Name : "+name+" | price : "+price);
    }
}

public class Practice {

    public static void main(String[] args )
    {
        Product p1 = new Product();
        Product p2 = new Product();

        p1.setproduct("Tile", 85);
        p2.setproduct("bori", 750);

        p1.printkro();
        p2.printkro();

        
    }
}
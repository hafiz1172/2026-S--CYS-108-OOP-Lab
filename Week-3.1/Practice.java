class Product{
    private String Name;
    private double Price;

    public String getName(){
        return Name;
    }
    public void setName(String Name ){
        this.Name = Name;
    }
    public double getPrice(){
        return Price;
    }
    public void setPrice(double Price){
        if (Price>0){
            this.Price = Price;

        }
        
    }
    @Override
    public String toString(){
        return "Name: " + Name + " Price : "+ Price;
    }
}
public class Practice{
    public static void main(String[] args) {
        Product pro = new Product();
        pro.setName("Bag");
        pro.setPrice(60);
        pro.setPrice(-50);

        System.out.println(pro.getName() + " and "+ pro.getPrice());
        System.out.println(pro);
    }
}
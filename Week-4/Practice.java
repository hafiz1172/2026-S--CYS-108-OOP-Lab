class MeterReading{
    private int units;
    public int getUnits(){
        return units ;
    }
    public void addUnits(int u){
        if (u > 0){
            units += u;
        }
    }
    public void resetMeter(){
        units = 0;
    }
}

public class Practice{
    public static void main(String[] args) {
        MeterReading customer = new MeterReading();
        customer.addUnits(40);
        System.out.println(customer.getUnits());
        customer.resetMeter();
        System.out.println(customer.getUnits());
    }
}
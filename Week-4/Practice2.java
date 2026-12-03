// class MeterReading{
//     private int units;
//     public int getUnits(){
//         return units ;
//     }
//     public MeterReading(){
//         units = 0;
//     }
//     public void addUnits(int u){
//         if (u > 0){
//             units += u;
//         }
//     }
//     public void resetMeter(){
//         units = 0;
//     }
// }

// public class Practice{
//     public static void main(String[] args) {
//         MeterReading customer = new MeterReading();
//         customer.addUnits(25);
//         System.out.println(customer.getUnits());
//         customer.resetMeter();
//         System.out.println(customer.getUnits());
//     }
// }

/**
 * Practice2
 */
class MeterReading{
    private int units;
    public MeterReading(){
        units = 0;
    }
    public MeterReading(int units ){
        if (units > 0){
            this.units = units;
        }
    }
    public int getUnits(){
        return this.units;
    }
    public void setUnits(int units){
        if(units >= 0){
            this.units += units;
        }
    }
    public void resetMeter(){
        this.units = 0;
    }
    @Override 
    public String toString(){
        return "Meter Units: " + this.units;
    }
    public void addUnits(int units){
        if(units > 0){
            this.units += units;
        }
    }
    
}
public class Practice2 {
    public static void main(String[] args) {
        MeterReading m1 = new MeterReading();
        m1.addUnits(40);
        System.out.println(m1);
        m1.resetMeter();
        System.out.println(m1);
    }

    
}

























class GyspsumBag
{
    private String batchCode;
    private int weightKg;

    public String getBatchCode(){
        return batchCode;
    }
    public void setBatchCode(String batchCode){
        if (batchCode != null && !batchCode.trim().isEmpty()){
            this.batchCode = batchCode.trim();
        }
    }
    public int getWeightKg(){
        return weightKg;
    }
    public void setWeightKg(int weightKg){
        if (weightKg>0){
            this.weightKg = weightKg;
        }
    }
}

public class Main{
    public static void main(String[] args){
        GyspsumBag bag = new GyspsumBag();
        bag.setBatchCode("PKV-02");
        bag.setWeightKg(40);
        bag.setWeightKg(10);

        System.out.println("Batch: "+ bag.getBatchCode()+" | Weight: "+ bag.getWeightKg());

    }
}
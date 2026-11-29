public class Practice {

    public static void main(String[] args )
    {
        int[] number = {65,82,45,90,58};
        int total = 0 ;

        for ( int i = 0; i < number.length; i++) {
            total =+ number[i];
            if (number[i]>=50) {
                System.out.printf("%i is greater than 50", number[i]);
            }
            else{
                System.out.printf("%i is smaller than 50.", number[i]);
            }

            
        }
        double avg = (double) total/number.length;
        System.out.printf("the total is %d and the average is %.2f",total , avg);
    }
}

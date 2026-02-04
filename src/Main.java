public class Main {
    public static int arraySum(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[1];

        }
        return sum ;
    }

    public static double avgArray(int[] numbers) {
        int sum = arraySum(numbers);
        return(double) sum / numbers.length;

        }
        public static void main(String[] args) {
        String name = "Dyka Adlero";
        String NIM = "2902719013";

        int[] numbers = {6,7,6,7,6};
        int sum = arraySum(numbers);
        double Avg = avgArray(numbers);

            System.out.println("Name: " + name);
            System.out.println("NIM: " + NIM);
            System.out.println("sum: " + sum);
            System.out.println("average: " + Avg);
    }
}
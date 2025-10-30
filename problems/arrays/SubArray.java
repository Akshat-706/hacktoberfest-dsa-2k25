public class SubArray {
    public static void printSubarrays(int numbers[]){
        int ts = 0; //to keep track of subarrays
        for(int i = 0; i < numbers.length; i++){
            int start = i;
            for(int j = i; j < numbers.length; j++){ //j starts from i coz we want subarrays not pairs (for single element subarray also )
                int end = j;
                //print subarray from start to end
                for(int k = start; k <= end; k++){
                    System.out.print(numbers[k] + " ");
                }
                ts++; //increment ts whenever a subarray is printed
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarrays: " + ts); //print total subarrays, print only once so outside the loop

        // total subarrays can also can be calculated using:
        System.out.println("Total subarrays using formula: " + (numbers.length*(numbers.length+1)/2));
    }
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        printSubarrays(numbers);
    }
}

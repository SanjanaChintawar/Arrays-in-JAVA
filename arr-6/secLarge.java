public class secLarge {
    public static void main(String[] args){
        int[] arr = {20,60,70,30,50,90};
        // largetst = 90, second largest = 70
        int secLarge = arr[0];
        int large = arr[0];

        for(int i = 0; i<arr.length; i++){
            if(arr[i] > large){
                secLarge = large;
                large = arr[i];
                
            }
        }
        System.err.println("Second largest: "+ secLarge);
    }
}

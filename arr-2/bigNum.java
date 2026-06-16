public class bigNum {
    //Find largest number in array
    public static void main(String[] args){
        int large = 0;
        int[] arr = {12,16,67,89,234,56,517,992,236,100};

        for(int num : arr){
            if(num > large){
                large = num;
            }
        }
        System.err.println("Large number : " + large);


    }
}

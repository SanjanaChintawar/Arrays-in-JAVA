public class smallNum {
    public static void main(String[] args){
        int[] arr = {13,56,78,12,11,789,99,100};
        int small = arr[0];

        for(int num : arr){
            if(small > num){
                small = num;
            }
        }
        System.err.println("Smallest number: " + small);
    }
}

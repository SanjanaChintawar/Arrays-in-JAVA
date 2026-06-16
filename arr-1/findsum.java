public class findsum{
    // find sum of elememts in array
    public static void main(String[] args){
        int sum = 0;
        int[] arr = {10,11,13,17,24,56};
        System.out.print("Array: ");

        for(int num : arr){
            sum+=num;
            System.out.print(num+" ");
        }
        System.err.println();
        System.out.println("Sum = "+ sum);

    }
}
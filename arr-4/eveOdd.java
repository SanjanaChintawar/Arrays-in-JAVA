public class eveOdd {
    public static void main(String[] args) {
        int even = 0;
        int odd = 0;
        int[] arr = {12,13,56,18,98,45,46,73,67, 99, 100,89,83,48,24};
        
       for(int i = 0; i < arr.length; i++){
        if(arr[i] % 2 == 0){
            even++;
        }
        else odd++;
       }
        System.err.println("Even numbers count : "+ even);
        System.err.println("odd numbers count : "+ odd);
    }
}


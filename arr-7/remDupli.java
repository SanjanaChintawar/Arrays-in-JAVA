import java.util.ArrayList;

public class remDupli {
    public static void main(String[] args) {

        int[] arr = {1,2,2,3,4,4,5,6,7,8,8,7,9};

        ArrayList<Integer> result = new ArrayList<>();

        for(int num : arr) {

            if(!result.contains(num)) {
                result.add(num);
            }
        }

        System.out.println(result);
    }
}
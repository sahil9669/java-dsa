package Arrays;
// import java.util.*;

public class LinearSearch{
    public static void main(String[] args) {
        int[] arr={2,4,5,6,8,9,23,87,32,34,12};

        linearSearch(4,arr);
    }

    public static void linearSearch(int val,int[] arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==val){
                System.out.println("The value is at index "+i);
                return;
            }
        }
        System.out.println("Value not Found");
    }
}
package lec6_exercise;
import java.util.Scanner;
import java.util.Arrays;
public class ex8_SortandSearch {
    public static void main (String[] args) {
        Scanner scanner = new Scanner (System.in);
        int[] numbers = new int[5];
        System.out.println("Nhap 5 so nguyen");
        for(int i=0; i<numbers.length; i++) {
            numbers[i]=scanner.nextInt();
        }
        Arrays.sort(numbers);
        System.out.println("Mang duoc sap xep :"+Arrays.toString(numbers));
        System.out.println("Nhap so can tim :");
        int target = scanner.nextInt();
        int index=-1;
        for(int i=0; i<numbers.length; i++) {
            if(numbers[i]==target) {
                index=i;
                break;
            }
        }
        if(index!=-1) {
            System.out.println("So " +target+ " tim thay duoc o chi so " +index );
        }else{
            System.out.println("So " +target+ " khong tim thay duoc");
        }
    }
    
}

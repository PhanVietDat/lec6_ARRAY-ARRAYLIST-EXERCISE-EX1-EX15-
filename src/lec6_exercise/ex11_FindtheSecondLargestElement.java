package lec6_exercise;
import java.util.Scanner;
public class ex11_FindtheSecondLargestElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap do dai mang: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhap cac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        if (n < 2) {
            System.out.println("Mang phai co it nhat 2 phan tu!");
        } else {
            int largest = Integer.MIN_VALUE;
            int secondLargest = Integer.MIN_VALUE;
            for (int num : arr) {
                if (num > largest) {
                    secondLargest = largest;  // cập nhật secondLargest
                    largest = num;            // cập nhật largest
                } else if (num > secondLargest && num != largest) {
                    secondLargest = num;
                }
            }
            if (secondLargest == Integer.MIN_VALUE) {
                System.out.println("Khong co phan tu lon thu hai (tat ca phan tu bang nhau).");
            } else {
                System.out.println("Phan tu lon thu hai la: " + secondLargest);
            }
        }
    }
}

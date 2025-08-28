package lec6_exercise;
import java.util.Scanner;
public class ex10_ConcatenateTwoArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhap do dai mang 1: ");
        int n1 = input.nextInt();
        int[] a1 = new int[n1];
        System.out.println("Nhap cac phan tu mang 1:");
        for (int i = 0; i < n1; i++) {
            a1[i] = input.nextInt();
        }
        System.out.print("Nhap do dai mang 2: ");
        int n2 = input.nextInt();
        int[] a2 = new int[n2];
        System.out.println("Nhap cac phan tu mang 2:");
        for (int i = 0; i < n2; i++) {
            a2[i] = input.nextInt();
        }
        int[] merged = mergeArrays(a1, a2);
        System.out.print("Mang sau khi gop: [");
        for (int i = 0; i < merged.length; i++) {
            System.out.print(merged[i]);
            if (i < merged.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static int[] mergeArrays(int[] a1, int[] a2) {
        int[] result = new int[a1.length + a2.length];
        for (int i = 0; i < a1.length; i++) {
            result[i] = a1[i];
        }
        for (int i = 0; i < a2.length; i++) {
            result[a1.length + i] = a2[i];
        }

        return result;
    }
}

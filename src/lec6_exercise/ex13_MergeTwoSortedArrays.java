package lec6_exercise;
import java.util.Scanner;
public class ex13_MergeTwoSortedArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhap do dai mang 1: ");
        int n1 = input.nextInt();
        int[] a1 = new int[n1];
        System.out.println("Nhap cac phan tu (tang dan) cua mang 1:");
        for (int i = 0; i < n1; i++) {
            a1[i] = input.nextInt();
        }
        System.out.print("Nhap do dai mang 2: ");
        int n2 = input.nextInt();
        int[] a2 = new int[n2];
        System.out.println("Nhap cac phan tu (tang dan) cua mang 2:");
        for (int i = 0; i < n2; i++) {
            a2[i] = input.nextInt();
        }
        int[] merged = mergeSortedArrays(a1, a2);
        System.out.print("Mang sau khi gop: [");
        for (int i = 0; i < merged.length; i++) {
            System.out.print(merged[i]);
            if (i < merged.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static int[] mergeSortedArrays(int[] a1, int[] a2) {
        int[] result = new int[a1.length + a2.length];
        int i = 0, j = 0, k = 0;
        while (i < a1.length && j < a2.length) {
            if (a1[i] <= a2[j]) {
                result[k++] = a1[i++];
            } else {
                result[k++] = a2[j++];
            }
        }
        while (i < a1.length) {
            result[k++] = a1[i++];
        }
        while (j < a2.length) {
            result[k++] = a2[j++];
        }
        return result;
    }
}
    


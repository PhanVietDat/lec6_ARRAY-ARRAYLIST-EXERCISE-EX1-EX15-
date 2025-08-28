package lec6_exercise;
 import java.util.ArrayList;
import java.util.Scanner;
public class ex15_ConvertBetweenArrayandArrayList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so luong phan tu: ");
        int n = Integer.parseInt(scanner.nextLine());  // dùng nextLine() để tránh lỗi
        String[] arr = new String[n];
        System.out.println("Nhap cac phan tu:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextLine();
        }
        ArrayList<String> list = arrayToArrayList(arr);
        System.out.println("ArrayList: " + list);
        String[] newArr = arrayListToArray(list);
        System.out.print("Array: [");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i]);
            if (i < newArr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static ArrayList<String> arrayToArrayList(String[] array) {
        ArrayList<String> result = new ArrayList<>();
        for (String s : array) {
            result.add(s);
        }
        return result;
    }
    public static String[] arrayListToArray(ArrayList<String> list) {
        return list.toArray(new String[0]);
    }
}

package lec6_exercise;
import java.util.ArrayList;
import java.util.Scanner;
public class ex14_RemovingElementsfromanArrayListduringIteration {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.print("Nhap so luong phan tu: ");
        int n = input.nextInt();
        System.out.println("Nhap cac phan tu:");
        for (int i = 0; i < n; i++) {
            numbers.add(input.nextInt());
        }
        System.out.println("Danh sach ban dau: " + numbers);
        for (int i = numbers.size() - 1; i >= 0; i--) {
            if (numbers.get(i) > 50) {
                numbers.remove(i);
            }
        }

        System.out.println("Danh sach sau khi xoa (>50): " + numbers);
    }
}

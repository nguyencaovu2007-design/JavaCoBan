import java.util.Scanner;
public class Xuathiennhieunhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Nhap so phan tu: ");
        n = sc.nextInt();
        int[] a = new int [n];
        for (int i = 0; i < n; i ++) {
            System.out.print("Nhap so phan tu: ");
            a[i] = sc.nextInt();
        }
        int maxIndex = 0;
        int value = a[0];
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j ++) {
                if (a[j] == a[i]) {
                    count++;
                }
            }
            if (count > maxIndex) {
                maxIndex = count;
                value = a[i];
            }
        }
        System.out.print("Phan tu xuat hien nhieu nhat la: " + value);
        System.out.print("\nSo lan xuat hien la: " + maxIndex);
    }
}
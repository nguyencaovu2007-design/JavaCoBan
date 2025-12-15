import java.util.Scanner;
public class Maxmin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Nhap so phan tu: ");
        n = sc.nextInt();
        int[] a = new int [n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu: ");
            a[i] = sc.nextInt();
        }
        int max = a[0];
        int min = a[0];
        for (int i = 0; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }
        System.out.print("So lon nhat la: " + max);
        System.out.print("\nSo be nhat la: " + min);
    }
}
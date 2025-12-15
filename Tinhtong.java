import java.util.Scanner;
public class Tinhtong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int sum = 0;
        System.out.print("nhap so phan tu: ");
        n = sc.nextInt();
        int[] a = new int [n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu ");
                a[i] = sc.nextInt();
                sum += a[i];
        }
        System.out.print("Tong cac phan tu la" + sum);
    }
}
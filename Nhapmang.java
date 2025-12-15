import java.util.Scanner;
public class Nhapmang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Nhap so phan tu: ");
        n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu: ");
            a[i] = sc.nextInt();
        }
        System.out.print("Mang vua nhap la: ");
        for (int i = 0; i < n; i++){
            System.out.print(a[i] + " " );
        }
    }
}
import java.util.Scanner;
public class Trungbinhduong {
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
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] > 0){
            sum += a[i];
        }
            }
        double avg = (double)sum / n;
        System.out.print("Trung binh cua mang la: " + avg);
    }
}
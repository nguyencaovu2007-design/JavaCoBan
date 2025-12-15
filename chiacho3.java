import java.util.Scanner;
public class chiacho3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, i;
        System.out.print("Nhap so n: ");
        n = sc.nextInt();
        int sum = 0;
        for (i = 0; i <= n; i++) {
            if (i % 3 == 0) {
                sum += i;
            }
        }
        System.out.print("Tong cac so chia het cho 3 la: " + sum);
    }
}
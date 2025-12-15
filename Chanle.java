import java.util.Scanner;
public class Chanle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Nhap so nguyen n: ");
        n = sc.nextInt();
        if (n % 2 == 0) {
            System.out.print("So chan");
        }else {
            System.out.print("So le ");
        }
    }
}
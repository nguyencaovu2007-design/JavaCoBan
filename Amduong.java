import java.util.Scanner;
public class Amduong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Nhap so nguyen: ");
        n = sc.nextInt();
        if (n > 0) {
            System.out.print("So Duong");
        }else {
            System.out.print("So Am");
        }
    }
}
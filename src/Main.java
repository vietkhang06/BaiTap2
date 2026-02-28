import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap a: ");
        double a = scanner.nextDouble();
        System.out.print("Nhap b: ");
        double b = scanner.nextDouble();
        System.out.print("Nhap c: ");
        double c = scanner.nextDouble();

        if(a == 0)
        {
            if(b == 0)
            {
                if(c == 0) System.out.println("Phuong trinh vo so nghiem !!!");
                else System.out.println("Phuong trinh vo nghiem !!!");
            }
            else
            {
                System.out.println("Phuong trinh co mot nghiem la: " + -c/b);
            }
        }
        else
        {
            double d = b * b - 4 * a * c;
            if(d < 0) System.out.println("Phuong trinh vo nghiem !!!");
            else if(d == 0) System.out.println("Phuong trinh co nghiem kep: " + -b/(2*a));
            else
            {
                double x1 = (-b + Math.sqrt(d)) / (2*a);
                double x2 = (-b - Math.sqrt(d)) / (2*a);
                System.out.println("Phuong trinh co hai nghiem phan biet x1 = " + x1 + " va nghiem x2 = " + x2);
            }
        }
        scanner.close();
    }
}
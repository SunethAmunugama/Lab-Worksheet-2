import java.util.Scanner;

public class Q1 {
    static void main(String[] args) {

        double a =2;
        double b =3;
        double c =4;

        //answer for a

        double s = Math.sqrt(b * b) + (4 * a * c);

        System.out.println("Square root for a : " + s);

        //answer for b

        double x =5;
        double y =6;

        double z = (x + (4 * Math.pow(y,3)));
        System.out.println("Square root for b: "+z);

        //answer for c

        double k = x*y;

        System.out.println("Cube root of x*y: "+Math.cbrt(k));

        //answer for d

        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter value for r(Radius): ");
        double r= scanner.nextInt();

        double d=(3.14*r*r);
        System.out.println("Radius:"+String.format("%.2f",d));

    }
}

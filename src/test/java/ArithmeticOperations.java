import org.junit.jupiter.api.Test;

public class ArithmeticOperations{
    @Test
    void ArithmeticOperations() {
        int a = 44;
        int b = 13;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));

        int c = 35;
        double u = 3.5;

        System.out.println("c + u = " + (c + u));
        System.out.println("c - u = " + (c - u));
        System.out.println("c * u = " + (c * u));
        System.out.println("c / u = " + (c / u));

        int x = 198;
        int y = 204;

        System.out.println("x < y  : " + (x < y));
        System.out.println("x > y  : " + (x > y));
        System.out.println("x >= y: " + (x >= y));
        System.out.println("y <= x: " + (y <= x));

        System.out.println(c == 35 && x == 198);


        System.out.println("Float.MAXVALUE  = " + Float.MAX_VALUE);
        System.out.println("Double.MAXVALUE = " + Double.MAX_VALUE);

        System.out.println("-Float.MAXVALUE  = " + (-Float.MAX_VALUE));
        System.out.println("-Double.MAXVALUE = " + (-Double.MAX_VALUE));


        System.out.println(Float.MAX_VALUE * 2);


    }

}

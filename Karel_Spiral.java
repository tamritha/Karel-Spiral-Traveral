package pragnya;
import java.util.Scanner;

public class Karel_Spiral {

    static int cspiral(int x, int y) {
        int k = Math.max(Math.abs(x), Math.abs(y));
        // int a = ((int) Math.pow((2*k+1), 2)-1);
        int a = (4*k*k) + (4*k);
        /*
        p, q, r, s can be variables that are midpoints
        m = (2k-1)^2  => previous sqaure exit-point + 1
        p = (m+d)/2     => a-7k
        q = (a+b)/2     => a-k
        r = (b+c)/2     => a-3k
        s = (c+d)/2     => a-5k
        */
        if (x == 0 && y == 0) return 0;
        if (x == k) return a-(5*k)-y;
        else if (x == -k) return a-k+y;
        else if (y == k) return a-(7*k)+x;
        else return a-(3*k)-x;
    }

    static String laripsc(int n) {
        int k = (int) Math.floor((Math.sqrt(n)+1)/2);
        // int a = ((int) Math.pow((2*k+1), 2)-1);
        int a = (4*k*k) + (4*k);
        if (n == 0) return "(0,0)";
        int p;
        if (n <= a-6*k) {
            p = (a-7*k)-n;
            return "("+(-p)+","+k+")";
        } else if (n <= a-4*k) {
            p = (a-5*k)-n;
            return "("+k+","+p+")";
        } else if (n <= a-2*k) {
            p = (a-3*k)-n;
            return "("+p+","+(-k)+")";
        } else {
            p = a-k-n;
            return "("+(-k)+","+(-p)+")";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter coordinates of point: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Number of steps taken to reach ("+x+","+y+") = "+cspiral(x, y));

        System.out.print("Enter number of steps: ");
        int n = sc.nextInt();
        System.out.println("In "+n+" steps, the point "+laripsc(n)+" is reached.");
        sc.close();
    }
}

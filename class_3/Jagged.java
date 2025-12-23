
import java.util.*;

class Jagged {
    public static void main(String[] args) 
    {
        try (Scanner sc = new Scanner(System.in)) {
            int arr[][] = new int[5][];
            arr[0] = new int[5];
            arr[1] = new int[2];
            arr[2] = new int[3];
            arr[3] = new int[4];
            arr[4] = new int[1];
            
            for(int a[] : arr)
            {
                for(int i=0; i<a.length; i++)
                {
                    a[i] = sc.nextInt();
                }
            }
            
            for(int a[] : arr)
            {
                System.out.println();
                for(int i=0; i<a.length; i++)
                {
                    System.out.print(a[i]+",");
                }
            }
        }
    }
}

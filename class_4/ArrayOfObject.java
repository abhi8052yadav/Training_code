class S1 {
    int roll_no;
    int marks;
    S1(int roll_no,int marks)
    {
        this.roll_no = roll_no;
        this.marks = marks;
    }
}


public class ArrayOfObject {
    public static void main(String[] args) {
        S1 arr[] = new S1[5];

        for(int i=0; i<arr.length; i++)
        {
            arr[i] = new S1(1+i, 90+i);
        }

        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].roll_no);
            System.out.println(arr[i].marks);
        }
    }
}

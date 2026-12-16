import java.util.Scanner;

public class insertionSort {
    public static void main(String args[])
    {
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        int marks[]=new int marks[n];
        for (int i=0;i<n;i++)
        {
            marks[i]=in.nextInt();
        }
        for (int i=1;i<n;i++) {
            int c=marks[i];
            int j=i-1;

            while (j>=0 && marks[j]<c) {
                marks[j+1]=marks[j];
                j--;
            }
            marks[j+1]=c;
        }
    }

}

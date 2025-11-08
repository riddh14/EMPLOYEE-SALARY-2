import java.util.Scanner;
public class EmployeeSalary
{
    public static void selectionSort(double[] a)
    {
        for(int i=0;i<a.length-1;i++)
        {
            int m=i;
            for(int j=i+1;j<a.length;j++)
            {
                if(a[j]<a[i])
                {
                    m=j;
                }
            }
            double t=a[m];
            a[m]=a[i];
            a[i]=t;
        }
    }
    public static void bubbleSort(double[] a)
    {
        for(int i=0;i<a.length-1;i++)
        {
            for(int j=0;j<a.length-i-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    double t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
        }
    }
    public static void displayTopFive(double[] a)
    {
        System.out.println("Top 5 highest salaries:");
        int c=0;
        for(int i=a.length-1;i>=0 && c<5;i--)
        {
            System.out.print(a[i]);
            c++;
        }
    }
    public static void main(String s[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of employees:");
        int n=sc.nextInt();
        double [] a=new double[n];
        
        System.out.println("Enter the salaries:");
        for(int i=0;i<n;i++)
        {
           a[i]=sc.nextDouble(); 
        }
        double [] b=a.clone();
        double []c=a.clone();
        selectionSort(b);
        System.out.println("\nAfter Selection Sort:");
        for(double x:b)
        {
            System.out.print(x+" ");
        }
        System.out.println();
        displayTopFive(b);
        
        bubbleSort(c);
        System.out.println("\nAfter Bubble Sort:");
        for(double x:c)
        {
            System.out.print(x+" ");
        }
        System.out.println();
        displayTopFive(c);
        
        sc.close();
    }
}
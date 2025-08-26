/*
import java.util.Scanner;
public class Method {
public int add(int a , int b)
{
return a + b;
}
public static void main(String[] args) {
    Method g=new Method();
    
    System.out.println(g.add(1,2));
}
}

import java.util.Scanner;
public class Method {

    public String name(String names)
    {
        return "Hello"+names;
    }
    public void sname()
    {
        System.out.println("this is name class");
    }
    public static void main(String[] args) {
      Method m=new Method();
      m.sname();
      String s=m.name("  Anuja");
      System.out.println(s);
    }
}
import java.util.Scanner;
public class Method {

    public void  even(int n)
    {
        if(n%2==0)
        {
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        Method m=new Method();
        m.even(num);
    }
}
    
import java.util.Scanner;
public class Method {

    public int square(int n)
    {
        return n*n;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);{
  int num=sc.nextInt();
  Method m=new Method();
 int s= m.square(num);
  System.out.println(s);
        }
    }
}

import java.util.Scanner;
public class Method {

    public void maximum(int n,int m)
    {
        if(n>m){
        System.out.println("max is n "+ n);
        }
        else{
          System.out.println("m is max "+ m);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        Method s=new Method();
        s.maximum(n,m);
    }
}
    
import java.util.Scanner;
public class Method {

   public void factorial(int n)
   {
    int fact=1;
    for(int i=1;i<=n;i++)
    {
        fact=fact*i;
    }
    System.out.println(fact);
   } 
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    Method g=new Method();
    g.factorial(num);
   }
}
   
  import java.util.Scanner;
  public class Method {
  
    public void rev(String s)
    {
        for(int i=s.length()-1;i>=0;i--)
        {
             char ch=s.charAt(i);
             System.out.print(ch+" ");
        }
        
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String ss=sc.nextLine();
        Method m=new Method();
        m.rev(ss);
    }
  }
    
import java.util.Scanner;
public class Method {

    public void prime(int n)
    {
        int count=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                count++;
            }
        }
        if(count==2)
        {
            System.out.println("prime");
        }
        else{
            System.out.println("not prime");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Method m=new Method();
        m.prime(n);
    }
}

import java.util.Scanner;
public class Method {

    public void countvowo(String s)
    {
        int count=0;
        int conso=0;
          for(int i=0;i<s.length();i++)
          {
            char ch=s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
            {
             count++;    
            }
            else{
                conso++;
            }
          }
          System.out.println(count);
          System.out.println(conso);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        Method m=new Method();
        m.countvowo(str);
    }
}
    
import java.util.Scanner;
public class Method {
public void max(int n, int arr[])
{
    int max=0;
     for(int i=0;i<n;i++)
     {
        if(arr[i]>max){
            max=arr[i];
        }
     }
     System.out.println(max);
}   
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++)
    {
        arr[i]=sc.nextInt();
    }
    Method m=new Method();
    m.max(n, arr);
} 
}

import java.util.*;
public class Method {
    public void sum(int n,int arr[])
    {
        int sum=0;
        for(int i=0;i<=n;i++)
        {
           sum+=i;
        }
        System.out.println(sum);
    }
    public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++)
    {
        arr[i]=sc.nextInt();
    }
    Method m=new Method();
    m.sum(n, arr);
}
}

import java.util.Scanner;
public class Method {
  public void palindrome(String s)
  {
    
    String rev="";
    for(int i=s.length()-1;i>=0;i--)
    {
      char ch=s.charAt(i);
      rev+=ch;
      
    }
    if(s.equals(rev))
    {
         System.out.println("palindrome");
    }
    else{
        System.out.println("not");
    }

  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine();
    Method m=new Method();
    m.palindrome(str);
  }
}
  
import java.util.Scanner;
public class Method {
public void fibonaci(int n)
{
    int first=0;
    int second=1;
  
   for(int i=0;i<n;i++)
   {
     System.out.print(first+" ");
         int temp=first+second;
         first=second;
         second=temp;
   }
   
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    Method m=new Method();
    m.fibonaci(num);
}
}

import java.util.Scanner;
public class Method {
    public void sub(int marks)
    {

    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int subj=sc.nextInt();

    }
}
import java.util.Scanner;
public class Method {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++)
    {
        arr[i]=sc.nextInt();
    }
    int max=0;
    for(int i=0;i<n;i++)
    {
        if(arr[i]>max)
        {
            max=arr[i];
            System.out.print(max+" ");
        }
    }
}
}
*/
import java.util.Scanner;
public class Method {
public void grade(int mark,int arr[])
{
    
    int sum=0;
int digit=String.valueOf(sum).length();
    for(int i=0;i<arr.length;i++)
    {
        sum+=i;
    }
    System.out.println(sum);
  double avg=sum/mark; 
if(avg<=100 && avg>=90)
{
    System.out.println("grade A");
} 
else if(avg>=90 && avg<=70)
{
    System.out.println("grade B");
}
else if(avg<=70 && avg >=60)
{
    System.out.println("grade C");
}
else{
    System.out.println("fail");
}
    
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int marks=sc.nextInt();
    int [] arr=new int[marks];
    for(int i=0;i<marks;i++)
    {
        arr[i]=sc.nextInt();
    }
    Method m=new Method();
    m.grade(marks, arr);
}
}

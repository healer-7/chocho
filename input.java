import java.util.*;
import java.io.*;
public class input{
public static void main(String args[]) throws Exception{
Scanner sc=new Scanner(System.in);
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.println("Enter number");
int n=sc.nextInt();
System.out.println(n);
System.out.println("enter array Size.");
int a= Integer.parseInt(br.readLine());
System.out.println(a);
int arr[]=new int[a];
for(int i=0;i<a;i++){
System.out.println("Enter Array Element");
arr[i]=Integer.parseInt(br.readLine());
}
System.out.println(Arrays.toString(arr));

}

}

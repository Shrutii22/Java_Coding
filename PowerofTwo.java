import java.util.Scanner;
public class PowerofTwo {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int val=sc.nextInt();
        if((val&(val-1))==0){
            System.out.println("power of two");

        }
        else{
            System.out.println("not a power of two");
        }

    }
}

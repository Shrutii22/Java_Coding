import java.util.Scanner;
class EqualNo{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter two values");

        int a,b;
        a=sc.nextInt();
        b=sc.nextInt();
        if((a^b)==0){
            System.out.print("equal numbers");
        }
        else{
            System.out.println("not equals");
        }

    }
}
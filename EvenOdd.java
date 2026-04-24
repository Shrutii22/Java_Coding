import java.util.Scanner;
class EvenOdd{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int val;
      val=sc.nextInt();
      if((val&1)==0){
        System.out.println("even");
      }
      else{
        System.out.println("odd");
      }

    }
}
import java.util.Scanner;
class CountSet{
    public static void main(String args[]){
        int val;
        Scanner sc=new Scanner(System.in);
        val=sc.nextInt();
        
        int count=0;
        while(val!=0){
        val=(val&(val-1));
            count++;

        }
        System.out.println("the one has repeated "+count +"times");

    }
}
import java.util.Scanner;
class Unique{

    public static void main(String args[]){
        int no;
        int result=0;
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[]{2,7,4,3,5,4,5};
        for(int i=0;i<arr.length;i++){
            result=result^arr[i];
        }

        System.out.println(result);
        

         

    }
}
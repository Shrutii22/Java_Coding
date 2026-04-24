import java.util.Scanner;
class MoreThanTwoUnique{

    public static void main(String args[]){
        int no;
        int count=0;
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[]{2,7,4,3,5,4,5};
		for(int i=0;i<arr.length;i++){
			for(int j=1;j<arr.length;j++){
				if(arr[i]==arr[j]){
					count=1;
					
		}
		
		}
		if(count!=1){
			System.out.println(arr[i]);
		}
		count=0;
		}
		
				
        
        

         

    }
}
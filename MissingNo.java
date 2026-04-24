import java.util.Scanner;

class MissingNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); 
        int arr[] = new int[n - 1];

     
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int xor1 = 0; 
        int xor2 = 0; 

        for (int i = 1; i <= n; i++) {
            xor1 = xor1 ^ i;
        }


        for (int i = 0; i < n - 1; i++) {
            xor2 = xor2 ^ arr[i];
        }

        int missing = xor1 ^ xor2;

        System.out.println("Missing number: " + missing);
    }
}
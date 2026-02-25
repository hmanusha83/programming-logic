 import java.util.Scanner; 
 class EvenOdd {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);      
        System.out.println("Enter a number: ");
        int num = A.nextInt();

        if(num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }

}

    


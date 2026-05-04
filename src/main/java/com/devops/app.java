import java.util.Scanner;

class Bill {
    public static void main(String[] args) { // Fixed: Capital 'S' in String
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter units: "); // Added a prompt
        int units = sc.nextInt();
        int bill;
        
        if (units <= 100) {
            bill = units * 1;
        } else {
            bill = units * 2;
        }
        
        System.out.print("Total Bill: " + bill);
    }
}


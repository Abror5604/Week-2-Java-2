import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Problem1
//        double priceC = 4.50;
//        double priceM = 3.00;
//        System.out.print("Enter quantity of cappuccinos: ");
//        int numCappuccinos = sc.nextInt();
//        System.out.print("Enter quantity of muffins: ");
//        int numMuffins = sc.nextInt();
//        double subtotal = (numCappuccinos * priceC) + (numMuffins * priceM);
//        double tax = subtotal * 0.08;
//        double Total = subtotal + tax + 5;
//        System.out.printf("Total price: $"+Total);

        //Problem2
//        double Distance = 570.0;
//        double a = 8.5;
//        double b = 12500.0;
//
//        // Calculations
//        double x = (Distance / 100) * a;
//        double totalCost = x * b;
//
//        // Output
//        System.out.println("Distance: " + Distance + " km");
//        System.out.println("Fuel Needed: " + a + " Liters");
//        System.out.println("Total Cost: " + totalCost + " UZS");

        //Problem3
//        System.out.print("Input: ");
//        int S = sc.nextInt();
//
//        int h = S / 3600;
//        int rS = S % 3600;
//
//        int m = rS/ 60;
//        int rs2 = rS % 60;
//
//        System.out.printf("Output: %d hours, %d minutes, %d seconds\n",
//                h, m, rs2);

        //Problem4
//        System.out.print("Input Age: ");
//        int age = sc.nextInt();
//        int price;
//        if (age >= 0 && age <= 12) {
//            price = 7;
//        } else if (age >= 13 && age <= 17) {
//            price = 10;
//        } else if (age >= 18 && age <= 64) {
//            price = 15;
//        } else {
//            price = 10;
//        }
//        System.out.println("Output Ticket Price: $" + price);

        //Problem5
//        System.out.print("Enter a year: ");
//        int year = sc.nextInt();
//        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
//            System.out.println(year + " -> Leap Year");
//        } else {
//            System.out.println(year + " -> Not a Leap Year");
//        }

        //Problem6
//        System.out.print("Input Weight (kg): ");
//        double w = sc.nextDouble();
//        double Cost;
//        if (w <= 2) {
//            Cost = 5.00;
//        } else if (w <= 10) {
//            Cost = 10.00;
//        } else {
//            double exWeight = w - 10;
//            Cost = 10.00 + (exWeight * 2.00);
//        }
//        System.out.printf("Output Shipping Cost: $%.2f\n", Cost);

        //Problem7
//        int PIN = 1234;
//        int max = 3;
//        boolean access = false;
//
//        for (int i = 1; i <= max; i++) {
//            System.out.print("Enter PIN: ");
//            int inputPIN = sc.nextInt();
//            if (inputPIN == PIN) {
//                System.out.println("Access Granted");
//                access = true;
//                break;
//            } else {
//                if (i < max) {
//                    System.out.println("Wrong password!!!, Try again");
//                }
//            }
//        }
//        if(!access)
//            System.out.println("Account Locked");

        //Problem8
//        double Population=100000;
//        int n=0;
//        while (Population<=200000){
//            Population=Population*1.05;
//            n++;
//            System.out.println("Year "+n+"\n"+Population);
//        }
//        System.out.println("It takes "+n+" years to reach 200 000");


        //Problem9
//        for (int i = 1; i <= 50; i++) {
//            if (i % 3 == 0 && i % 5 == 0) {
//                System.out.println(i+" (FizzBuzz)");
//            }
//            else if (i % 3 == 0) {
//                System.out.println(i+" (Fizz)");
//            }
//            else if (i % 5 == 0) {
//                System.out.println(i+" (Buzz)");
//            }
//            else {
//                System.out.println(i);
//            }
//        }

        //Problem10
//        double balance = 1000.00;
//        double interest = 0.05;
//        System.out.print("Enter the number of years: ");
//        int years = sc.nextInt();
//        for (int i = 1; i <= years; i++) {
//            balance = balance + (balance * interest);
//            System.out.printf("Year %d: $%.2f\n", i, balance);
//        }
    }
}
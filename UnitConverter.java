import java.util.Scanner;

public class UnitConverter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        String n;

        do{
            System.out.println("Enter Your Value: ");
            double val=sc.nextDouble();

            System.out.println("===========================");
            System.out.println("     UNIT CONVERTER");
            System.out.println("===========================");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Kilometer to Mile");
            System.out.println("4. Mile to Kilometer");
            System.out.println("5. Kilogram to Pound");
            System.out.println("6. Meter to Centimeter");
            System.out.println("0. Exit");
            System.out.println("===========================");
            System.out.print("Enter your choice: ");
            choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Result :"+celsiusToFahrenheit(val));
                    break;

                case 2:
                    System.out.println("Result :"+fahrenheitToCelsius(val));
                    break;

                case 3:
                    System.out.println("Result :"+kmToMile(val));
                    break;

                case 4:
                    System.out.println("Result :"+mileToKm(val));
                    break;

                case 5:
                    System.out.println("Result :"+kgToPound(val));
                    break;

                case 6:
                    System.out.println("Result :"+meterToCm(val));
                    break;

                default:
                    System.out.println("Thank You!");
            }

            System.out.println("Continue: (y/n) ");
            n=sc.next();
        }while(n.equals("y"));
    }

    public static double celsiusToFahrenheit(double C) {
        return (C * 9.0 / 5.0) + 32.0;
    }

    public static double fahrenheitToCelsius(double F) {
        return (F - 32.0) * 5.0 / 9.0;
    }

    public static double kmToMile(double km) {
        return km * 0.621371;
    }

    public static double mileToKm(double mile) {
        return mile * 1.60934;
    }

    public static double meterToCm(double meter) {
        return meter * 100.0;
    }

    public static double kgToPound(double kg) {
        return kg * 2.20462;
    }

    public static double hourToMinute(double hour) {
        return hour * 60.0;
    }

    public static double minuteToSecond(double minute) {
        return minute * 60.0;
    }
}

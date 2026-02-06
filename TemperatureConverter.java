import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        
     
        System.out.println("===================================");
        System.out.println("     TEMPERATURE CONVERTER");
        System.out.println("===================================");
        
        
        System.out.print("Enter the temperature value: ");
        double temperature = scanner.nextDouble();
        
        
        System.out.print("Enter the unit (C for Celsius, F for Fahrenheit): ");
        char unit = scanner.next().toUpperCase().charAt(0);
        
        
        if (unit == 'C') {
            // Convert Celsius to Fahrenheit
            // Formula: F = (C × 9/5) + 32
            double fahrenheit = (temperature * 9.0 / 5.0) + 32;
            
           
            System.out.println("\n--- Conversion Result ---");
            System.out.printf("%.2f°C = %.2f°F%n", temperature, fahrenheit);
            
        } else if (unit == 'F') {
            // Convert Fahrenheit to Celsius
            // Formula: C = (F - 32) × 5/9
            double celsius = (temperature - 32) * 5.0 / 9.0;
            
            
            System.out.println("\n--- Conversion Result ---");
            System.out.printf("%.2f°F = %.2f°C%n", temperature, celsius);
            
        } else {
            
            System.out.println("\nError: Invalid unit! Please enter 'C' or 'F'.");
        }
        
       
        scanner.close();
        
        System.out.println("===================================");
    }
}
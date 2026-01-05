package com.shadowfoxbeginner;

import java.util.Scanner;
import java.util.ArrayList;

public class Calculator {
    
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> history = new ArrayList<>();
    
    public static void main(String[] args) {
        
        System.out.println("========================================");
        System.out.println("   ENHANCED CALCULATOR :)");
        System.out.println("========================================\n");
        
        boolean running = true;
        
        while(running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Basic Operations");
            System.out.println("2. Scientific Calculator");
            System.out.println("3. Unit Converter");
            System.out.println("4. Show History");
            System.out.println("5. Exit");
            System.out.print("\nYour choice: ");
            
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    basicOperations();
                    break;
                case 2:
                    scientificCalc();
                    break;
                case 3:
                    unitConverter();
                    break;
                case 4:
                    showHistory();
                    break;
                case 5:
                    System.out.println("\nThanks for using! Bye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again!");
            }
        }
        sc.close();
    }
    
    // basic arithmetic stuff
    static void basicOperations() {
        System.out.println("\n=== BASIC OPERATIONS ===");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulus");
        System.out.print("Choose operation: ");
        
        int op = sc.nextInt();
        
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();
        
        double result = 0;
        String operation = "";
        
        try {
            switch(op) {
                case 1:
                    result = num1 + num2;
                    operation = num1 + " + " + num2 + " = " + result;
                    break;
                case 2:
                    result = num1 - num2;
                    operation = num1 + " - " + num2 + " = " + result;
                    break;
                case 3:
                    result = num1 * num2;
                    operation = num1 + " × " + num2 + " = " + result;
                    break;
                case 4:
                    if(num2 == 0) {
                        System.out.println("Error! Cannot divide by zero.");
                        return;
                    }
                    result = num1 / num2;
                    operation = num1 + " ÷ " + num2 + " = " + result;
                    break;
                case 5:
                    result = num1 % num2;
                    operation = num1 + " % " + num2 + " = " + result;
                    break;
                default:
                    System.out.println("Invalid operation!");
                    return;
            }
            
            System.out.println("\nResult: " + result);
            addToHistory(operation);
            
        } catch(Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }
    
    // scientific calculator 
    static void scientificCalc() {
        System.out.println("\n=== SCIENTIFIC CALCULATOR ===");
        System.out.println("1. Square Root");
        System.out.println("2. Power (x^y)");
        System.out.println("3. Square");
        System.out.println("4. Cube");
        System.out.print("Choose: ");
        
        int choice = sc.nextInt();
        
        try {
            switch(choice) {
                case 1:
                    System.out.print("Enter number: ");
                    double n = sc.nextDouble();
                    if(n < 0) {
                        System.out.println("Can't find square root of negative number!");
                        return;
                    }
                    double sqrtResult = Math.sqrt(n);
                    System.out.println("√" + n + " = " + sqrtResult);
                    addToHistory("√" + n + " = " + sqrtResult);
                    break;
                    
                case 2:
                    System.out.print("Enter base: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter power: ");
                    double power = sc.nextDouble();
                    double powResult = Math.pow(base, power);
                    System.out.println(base + "^" + power + " = " + powResult);
                    addToHistory(base + "^" + power + " = " + powResult);
                    break;
                    
                case 3:
                    System.out.print("Enter number: ");
                    double sq = sc.nextDouble();
                    double sqResult = sq * sq;
                    System.out.println(sq + "² = " + sqResult);
                    addToHistory(sq + "² = " + sqResult);
                    break;
                    
                case 4:
                    System.out.print("Enter number: ");
                    double cb = sc.nextDouble();
                    double cbResult = cb * cb * cb;
                    System.out.println(cb + "³ = " + cbResult);
                    addToHistory(cb + "³ = " + cbResult);
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // unit conversions
    static void unitConverter() {
        System.out.println("\n=== UNIT CONVERTER ===");
        System.out.println("1. Temperature");
        System.out.println("2. Currency");
        System.out.println("3. Length");
        System.out.print("Choose: ");
        
        int choice = sc.nextInt();
        
        switch(choice) {
            case 1:
                convertTemperature();
                break;
            case 2:
                convertCurrency();
                break;
            case 3:
                convertLength();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    static void convertTemperature() {
        System.out.println("\n--- Temperature Converter ---");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.print("Choose: ");
        
        int opt = sc.nextInt();
        System.out.print("Enter value: ");
        double temp = sc.nextDouble();
        double converted = 0;
        String conversionStr = "";
        
        switch(opt) {
            case 1:
                converted = (temp * 9/5) + 32;
                conversionStr = temp + "°C = " + converted + "°F";
                break;
            case 2:
                converted = (temp - 32) * 5/9;
                conversionStr = temp + "°F = " + converted + "°C";
                break;
            case 3:
                converted = temp + 273.15;
                conversionStr = temp + "°C = " + converted + "K";
                break;
            default:
                System.out.println("Wrong choice!");
                return;
        }
        
        System.out.println("Result: " + conversionStr);
        addToHistory(conversionStr);
    }
    
    static void convertCurrency() {
        System.out.println("\n--- Currency Converter ---");
        System.out.println("1. USD to INR");
        System.out.println("2. INR to USD");
        System.out.println("3. EUR to INR");
        System.out.print("Choose: ");
        
        int opt = sc.nextInt();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        double converted = 0;
        String conversionStr = "";
        
        // exchange rates 
        double usdToInr = 83.12;
        double eurToInr = 90.45;
        
        switch(opt) {
            case 1:
                converted = amount * usdToInr;
                conversionStr = "$" + amount + " = ₹" + converted;
                break;
            case 2:
                converted = amount / usdToInr;
                conversionStr = "₹" + amount + " = $" + converted;
                break;
            case 3:
                converted = amount * eurToInr;
                conversionStr = "€" + amount + " = ₹" + converted;
                break;
            default:
                System.out.println("Invalid option!");
                return;
        }
        
        System.out.println("Result: " + conversionStr);
        addToHistory(conversionStr);
    }
    
    static void convertLength() {
        System.out.println("\n--- Length Converter ---");
        System.out.println("1. Meters to Kilometers");
        System.out.println("2. Kilometers to Miles");
        System.out.println("3. Feet to Meters");
        System.out.print("Choose: ");
        
        int opt = sc.nextInt();
        System.out.print("Enter value: ");
        double length = sc.nextDouble();
        double converted = 0;
        String conversionStr = "";
        
        switch(opt) {
            case 1:
                converted = length / 1000;
                conversionStr = length + "m = " + converted + "km";
                break;
            case 2:
                converted = length * 0.621371;
                conversionStr = length + "km = " + converted + " miles";
                break;
            case 3:
                converted = length * 0.3048;
                conversionStr = length + "ft = " + converted + "m";
                break;
            default:
                System.out.println("Wrong choice!");
                return;
        }
        
        System.out.println("Result: " + conversionStr);
        addToHistory(conversionStr);
    }
    
    // store calculation in history
    static void addToHistory(String calc) {
        if(history.size() >= 10) {
            history.remove(0); 
        }
        history.add(calc);
    }
    
    // History
    static void showHistory() {
        System.out.println("\n=== CALCULATION HISTORY ===");
        if(history.isEmpty()){
            System.out.println("No history yet!");
        } else {
            for(int i = 0; i < history.size(); i++) {
                System.out.println((i+1) + ". " + history.get(i));
            }
        }
    }
}
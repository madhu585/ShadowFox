// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.InputMismatchException;
import java.util.Scanner;

public class EnhancedCalculator {
   static Scanner sc;

   public EnhancedCalculator() {
   }

   public static void main(String[] var0) {
      boolean var1 = true;

      while(var1) {
         System.out.println("\n===== JAVA ENHANCED CALCULATOR =====");
         System.out.println("1. Addition");
         System.out.println("2. Subtraction");
         System.out.println("3. Multiplication");
         System.out.println("4. Division");
         System.out.println("5. Square Root");
         System.out.println("6. Exponentiation");
         System.out.println("7. Temperature Conversion");
         System.out.println("8. Currency Conversion (INR to USD)");
         System.out.println("9. Exit");

         try {
            System.out.print("Enter your choice: ");
            int var2 = sc.nextInt();
            switch (var2) {
               case 1:
                  add();
                  break;
               case 2:
                  subtract();
                  break;
               case 3:
                  multiply();
                  break;
               case 4:
                  divide();
                  break;
               case 5:
                  squareRoot();
                  break;
               case 6:
                  exponent();
                  break;
               case 7:
                  temperatureConversion();
                  break;
               case 8:
                  currencyConversion();
                  break;
               case 9:
                  var1 = false;
                  System.out.println("Calculator Closed.");
                  break;
               default:
                  System.out.println("Invalid option.");
            }
         } catch (InputMismatchException var3) {
            System.out.println("Invalid input! Please enter numbers only.");
            sc.nextLine();
         }

         if (var1) {
            System.out.print("\nDo you want to continue? (yes/no): ");
            String var4 = sc.next();
            if (!var4.equalsIgnoreCase("yes")) {
               var1 = false;
            }
         }
      }

      sc.close();
   }

   static BigDecimal getNumber() {
      return new BigDecimal(sc.next());
   }

   static void add() {
      System.out.print("Enter first number: ");
      BigDecimal var0 = getNumber();
      System.out.print("Enter second number: ");
      BigDecimal var1 = getNumber();
      BigDecimal var2 = var0.add(var1);
      System.out.println("Result = " + String.valueOf(var2));
   }

   static void subtract() {
      System.out.print("Enter first number: ");
      BigDecimal var0 = getNumber();
      System.out.print("Enter second number: ");
      BigDecimal var1 = getNumber();
      BigDecimal var2 = var0.subtract(var1);
      System.out.println("Result = " + String.valueOf(var2));
   }

   static void multiply() {
      System.out.print("Enter first number: ");
      BigDecimal var0 = getNumber();
      System.out.print("Enter second number: ");
      BigDecimal var1 = getNumber();
      BigDecimal var2 = var0.multiply(var1);
      System.out.println("Result = " + String.valueOf(var2));
   }

   static void divide() {
      System.out.print("Enter first number: ");
      BigDecimal var0 = getNumber();
      System.out.print("Enter second number: ");
      BigDecimal var1 = getNumber();

      try {
         BigDecimal var2 = var0.divide(var1, 10, RoundingMode.HALF_UP);
         System.out.println("Result = " + String.valueOf(var2));
      } catch (ArithmeticException var3) {
         System.out.println("Error: Cannot divide by zero.");
      }

   }

   static void squareRoot() {
      System.out.print("Enter number: ");
      double var0 = sc.nextDouble();
      double var2 = Math.sqrt(var0);
      System.out.println("Square Root = " + var2);
   }

   static void exponent() {
      System.out.print("Enter base: ");
      double var0 = sc.nextDouble();
      System.out.print("Enter exponent: ");
      double var2 = sc.nextDouble();
      double var4 = Math.pow(var0, var2);
      System.out.println("Result = " + var4);
   }

   static void temperatureConversion() {
      System.out.println("1. Celsius to Fahrenheit");
      System.out.println("2. Fahrenheit to Celsius");
      int var0 = sc.nextInt();
      if (var0 == 1) {
         System.out.print("Enter Celsius: ");
         double var1 = sc.nextDouble();
         double var3 = var1 * (double)9.0F / (double)5.0F + (double)32.0F;
         System.out.println("Fahrenheit = " + var3);
      } else if (var0 == 2) {
         System.out.print("Enter Fahrenheit: ");
         double var5 = sc.nextDouble();
         double var6 = (var5 - (double)32.0F) * (double)5.0F / (double)9.0F;
         System.out.println("Celsius = " + var6);
      }

   }

   static void currencyConversion() {
      System.out.print("Enter amount in INR: ");
      BigDecimal var0 = getNumber();
      BigDecimal var1 = new BigDecimal("0.012");
      BigDecimal var2 = var0.multiply(var1);
      System.out.println("USD = " + String.valueOf(var2));
   }

   static {
      sc = new Scanner(System.in);
   }
}
/*
############################################################################################################################################################################
########################################### Basic Calculator made with Java  ###############################################################################################
########################################### Developer: Marcos Zepeda Mercado ###############################################################################################
############################################################################################################################################################################
*/
// Libraries
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Locale;


public class Main {
    public static void main(String[] args) {
        int option = 0;
        double num1,num2;
        Operations exec = new Operations();
        Scanner reader = new Scanner(System.in);
        String operatingSystem = System.getProperty("os.name").toLowerCase();
        reader.useLocale(java.util.Locale.US); //Make reader able to read numbers using '.'
        Locale.setDefault(Locale.US);//Set the print to use '.' instead of ','

        do {
            System.out.println("=============== Welcome to the Basic Java Calculator made in Java! ===============");
            System.out.println("Please select one of the following operations");
            System.out.println("1-Add");
            System.out.println("2-Subtract");
            System.out.println("3-Multiplication");
            System.out.println("4-Division");
            System.out.println("5-Power");
            System.out.println("6-Square root");
            System.out.println("9-Quit");
            option = readNextInt(reader, "Your option: ");
            switch (option) {
                case 1:
                    System.out.println();
                    System.out.println("Option add ");
                    double[] numsAdd = readDoubleNumbers(reader);

                    System.out.printf("The result is %.4f%n", exec.add(numsAdd));
                    break;
                
                case 2:
                    num1 = readNextDouble(reader, "Please enter the first number: ");
                    num2 = readNextDouble(reader, "Please enter the second number: ");

                    System.out.println("The result of " + num1 + " - " + num2 + " is " + exec.subtract(num1,num2));
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Option multiplication");
                    double[] numsMult = readDoubleNumbers(reader);

                    System.out.printf("The result is %.4f%n", exec.multiplication(numsMult));

                    break;
                case 4:
                    System.out.println("Option division!");
                    num1 = readNextDouble(reader, "Please enter the first number: ");
                    num2 = readNextDouble(reader, "Please enter the second number: ");
                    while(num2 == 0) {
                        System.out.println("Remember that the second number must be different that 0!");
                        num2 = readNextDouble(reader, "Please enter the second number: ");
                    }
                    System.out.printf("The result of " + num1 + "/" + num2 + " is: %.4f%n",exec.division(num1,num2));
                    break;
                case 5:
                    System.out.println("Option Power!");
                    num1 = readNextDouble(reader, "Please enter the base: ");
                    num2 = readNextDouble(reader, "Please enter the exponent: ");
                    System.out.println("The result of " + num1 + "^" + num2 + " is: " + Math.pow(num1,num2));
                    break;
                case 6:
                    System.out.println("Option Square root!");
                    num1 = readNextDouble(reader, "Please enter the number: ");
                    System.out.println("The square root of " + num1 + " is: " + Math.sqrt(num1));
                    break;
                case 9:
                    System.out.println("Leaving the Basic Java Calculator!");
                    break;
                default:
                    System.out.println("Invalid option!");
                    break;
            }
            pauseandClearScreen(reader,operatingSystem);

        }while(option != 9);
        reader.close();

    }

    public static void pauseandClearScreen(Scanner sc,String system) {
        System.out.println("\nPress any key to continue...");
        // Limpiamos cualquier residuo del buffer antes de esperar el Enter
        sc.nextLine(); 
        sc.nextLine(); 

        try {
            if (system.contains("win")) {
                // Comando para Windows (limpia el buffer de la CMD)
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Código ANSI para Linux, macOS y terminales modernas
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Si falla por alguna razón (permisos, etc.), al menos damos espacio
            for (int i = 0; i < 50; i++) System.out.println();
        }
    }

    private static double[] readDoubleNumbers(Scanner reader) {
        int n = readNextInt(reader, "How many numbers?: ");
        double[] numbers = new double[n];
        double num = 0;

        for(int x = 0; x < n; x++) {
            num = readNextDouble(reader, "Number " + (x + 1) + ": ");
            numbers[x] = num;
        }

        return numbers; 
    }   

    private static double readNextDouble(Scanner reader,String message) {
        double num = 1;
        boolean isValid = false;
        while(!isValid) {
            try {
                System.out.print(message);
                num = reader.nextDouble();
                isValid = true;
            } catch(InputMismatchException e){
                System.out.println("Error: That is not a valid number! Try again.");
                reader.nextLine();
            }
        }

        return num;
    }

    private static int readNextInt(Scanner reader,String message) {
        int num = 1;
        boolean isValid = false;
        while(!isValid) {
            try {
                System.out.print(message);
                num = reader.nextInt();
                isValid = true;
            } catch(InputMismatchException e){
                System.out.println("Error: That is not a valid number! Try again.");
                reader.nextLine();
            }
        }

        return num;
    }

}

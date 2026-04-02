/*
############################################################################################################################################################################
########################################### Basic Calculator made with Java
########################################### Developer: Marcos Zepeda Mercado
############################################################################################################################################################################
*/
// Libraries


public class Operations {
    public double add(double[] numbers) {
        double ans = 0;
        for(double number:numbers) ans += number;
        return ans;
    }
    public double subtract(double num1,double num2) {
        return num1 - num2;
    }
    public double multiplication(double[] numbers) {
        double ans = 1;
        for(double number:numbers) ans *= number;
        return ans;
    }
    public double division(double num1, double num2) {
        return num1 / num2;
    }
}
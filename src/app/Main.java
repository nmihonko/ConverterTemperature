package app;

public class Main {

    static void main(String[] args) {
        System.out.println("Converter App.");
        System.out.println("App for temperature converting");

        double fahrenheit = 34;
        double celsius = convFahrenheitToCelsius(fahrenheit);

        System.out.println(String.format("Temperature: %.2fF = %.2fC", fahrenheit, celsius));
    }

    private static double convFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}
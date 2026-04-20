package app;

public class Main {

    static void main(String[] args) {
        System.out.println("Converter App.");
        System.out.println("App for temperature converting");

        double celsius = 25;

        double fahrenheit = convCelsiusToFahrenheit(celsius);

        System.out.println(String.format("Temperature: %.2fC = %.2fF", celsius, fahrenheit));
    }

    private static double convCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
}
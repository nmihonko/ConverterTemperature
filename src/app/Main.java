package app;

public class Main {
    private static final double CONV_CLS = 32;
    static void main(String[] args) {
        System.out.println("Converter App.");
        System.out.println("App for temperature converting");

        double fahrenheit = 34;
        double celsius = convFahrenheitToCelsius(fahrenheit);

        double cls = 25;
        double frt = convCelsiusToFahrenheit(cls);

        System.out.println(String.format("Temperature: %.2fF = %.2fC", fahrenheit, celsius));
        System.out.println(String.format("Temperature: %.2fC = %.2fF", cls, frt));
    }

    private static double convFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - CONV_CLS) * 5 / 9;
    }

    private static double convCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + CONV_CLS;
    }
}
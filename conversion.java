/** *****************************************************************
    conversion.java
    Converts various measures from one unit to another

    @author Jeff Offutt & Ren Li

        @version 1.0    October 2000
        @version 2.0    June 2015
        @version 2.1    January 2020
********************************************************************* */


// Import Java Libraries
import java.util.*;

// conversion class
//
// CONSTRUCTOR: no constructor specified (default)
//
// ****************  PUBLIC OPERATIONS  **********************************
// void  doGet()      --> Uses PrintHead() and PrintForm() to print the screen
// void  PrintHead()  --> Generates the head of the web page
// void  PrintForm()  --> Generates the form of the web page
// void  doPost()     --> Handles the conversions
// float convertX2Y() --> One for each conversion pair
//*************************************************************************
//
// The possible IOException on the PrintWriter is thrown up.

public class conversion {

    //rounding decimal point
    public int roundDecimal = 0;

   //get inputs
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    conversion conv = new conversion();

    //print webpage titles/headers
    System.out.println("Measurement Units Conversion");
    System.out.println("On-line Measurement Conversion");
    System.out.println("Jeff Offutt and Ren Li");
    System.out.println("Conversion units: F, C, in, cm, ft, m, mi, km, gal, L, oz, g, lb, kg, hr, sec");

    //run program until user quits
    while (true) {
        System.out.println("Enter unit to convert from, 'accuracy', or type quit");
        String origUnit = sc.nextLine().trim(); //original unit

        //quit case
        if (origUnit.equalsIgnoreCase("quit")) {
            System.out.println("Quitting");
            break;
        }

        //read rounding accuracy from user, default is 0
        if (origUnit.equalsIgnoreCase("accuracy")) {
                System.out.print("Enter decimal places (0-4): ");
                String digitsStr = sc.nextLine().trim();
                try {
                    int accuracy = Integer.parseInt(digitsStr);
                    if (accuracy >= 0 && accuracy <= 4) {
                        conv.roundDecimal = accuracy;
                        System.out.println("Accuracy set to " + accuracy);
                    } else {
                        System.out.println("Accuracy must be between 0-4");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid accuracy value, enter a number 0-4");
                }
                continue;
            }

        //prompt user for value
        System.out.print("Enter value: ");
        String value = sc.nextLine().trim();

        //unit cases
        try {
            float result;
            switch (origUnit) {
                case "F":
                    result = conv.convertF2C(value);
                    System.out.println("C = " + result);
                    break;
                case "C":
                    result = conv.convertC2F(value);
                    System.out.println("F = " + result);
                    break;
                case "in":
                    result = conv.convertIn2Cm(value);
                    System.out.println("cm = " + result);
                    break;
                case "cm":
                    result = conv.convertCm2In(value);
                    System.out.println("in = " + result);
                    break;
                case "ft":
                    result = conv.convertF2M(value);
                    System.out.println("m = " + result);
                    break;
                case "m":
                    result = conv.convertM2F(value);
                    System.out.println("ft = " + result);
                    break;
                case "mi":
                    result = conv.convertM2K(value);
                    System.out.println("km = " + result);
                    break;
                case "km":
                    result = conv.convertK2M(value);
                    System.out.println("mi = " + result);
                    break;
                case "gal":
                    result = conv.convertG2L(value);
                    System.out.println("L = " + result);
                    break;
                case "L":
                    result = conv.convertL2G(value);
                    System.out.println("gal = " + result);
                    break;
                case "oz":
                    result = conv.convertOz2G(value);
                    System.out.println("g = " + result);
                    break;
                case "g":
                    result = conv.convertG2Oz(value);
                    System.out.println("oz = " + result);
                    break;
                case "lb":
                    result = conv.convertLb2K(value);
                    System.out.println("kg = " + result);
                    break;
                case "kg":
                    result = conv.convertK2Lb(value);
                    System.out.println("lb = " + result);
                    break;
                case "hr":
                    result = conv.convertHr2Sec(value);
                    System.out.println("sec = " + result);
                    break;
                case "sec":
                    result = conv.convertSec2Hr(value);
                    System.out.println("hr = " + result);
                    break;
                //new cases
                case "mph":
                    result = conv.convertMph2Kph(value);
                    System.out.println("kph = " + result);
                    break;
                case "kph":
                    result = conv.convertKph2Mph(value);
                    System.out.println("mph = " + result);
                    break;
                case "K":
                    result = conv.convertK2C(value);
                    System.out.println("C = " + result);
                    break;
                case "CK":
                    result = conv.convertC2K(value);
                    System.out.println("K = " + result);
                    break;
                default:
                    System.out.println("Unsupported unit");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
    }

    //close scanner
    sc.close();
   }

    //round to given number of decimal places
    public double roundTo(double value, int places) {
        double multiplier = Math.pow(10, places);
        return Math.round(value * multiplier) / multiplier;
    }

    //automate conversion for less duplicated functionality
    public float convert(String valueStr, java.util.function.DoubleUnaryOperator formula) {
        double num = Double.parseDouble(valueStr);
        //num = roundTo(num, roundDecimal);
        double result = formula.applyAsDouble(num);
        return (float) roundTo(result, roundDecimal);
    }

    /* Conversion Methods */
    //convert F to C
    public float convertF2C(String s) {
        return convert(s, n -> ((n - 32.0) * 5.0) / 9.0); 
    }
    
    //convert C to F
    public float convertC2F(String s) {
        return convert(s, n -> (n * 9.0 / 5.0) + 32.0);
    }

    //convert in to cm
    public float convertIn2Cm(String s) {
        return convert(s, n -> n * 2.54);
    }
    
    //convert cm to in
    public float convertCm2In(String s) {
        return convert(s, n -> n * 0.3937);
    }

    //convert ft to m
    public float convertF2M(String s) {
        return convert(s, n -> n * 0.3048);
    }
    
    //convert m to ft
    public float convertM2F(String s) {
        return convert(s, n -> n / 0.3048);
    }

    //convert mi to km
    public float convertM2K(String s) {
        return convert(s, n -> n * 1.609);
    }
   
    //convert km to mi
    public float convertK2M(String s) {
        return convert(s, n -> n * 0.6214); 
    }

    //convert gals to L
    public float convertG2L(String s) {
        return convert(s, n -> n * 3.785);
    }
    
    //convert L to gal
    public float convertL2G(String s) {
        return convert(s, n -> n / 3.785);
    }

    //convert oz to g
    public float convertOz2G(String s) {
        return convert(s, n -> n * 28.35);
    }
    
    //convert gs to oz
    public float convertG2Oz(String s) {
        return convert(s, n -> n / 28.35);
    }

    //convert lbs to kgs
    public float convertLb2K(String s) {
        return convert(s, n -> n * 0.4536);
    }
    
    //convert kgs to lbs
    public float convertK2Lb(String s) {
        return convert(s, n -> n * 2.205);
    }

    //convert hrs to secs
    public float convertHr2Sec(String s) {
        return convert(s, n -> n * 3600.0);
    }
   
    //convert secs to hrs
    public float convertSec2Hr(String s) {
        return convert(s, n -> n / 3600.0);
    }

    //convert mph to kph
    public float convertMph2Kph(String s) {
        return convert(s, n -> n * 1.60934);
    }

    //convert kph to mph
    public float convertKph2Mph(String s) {
        return convert(s, n -> n * 0.621371);
    }

    //convert K to C
    public float convertK2C(String s) {
        return convert(s, n -> n - 273.15);
    }

    //convert C to K
    public float convertC2K(String s) {
        return convert(s, n -> n + 273.15);
    }
}
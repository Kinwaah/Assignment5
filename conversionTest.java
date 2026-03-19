import static org.junit.jupiter.api.Assertions.*;
import java.util.function.Supplier;
import org.junit.jupiter.api.*;

public class conversionTest {
    private conversion conv;

    @BeforeEach
    public void setup() {
        conv = new conversion();
    }

    //helper to set accuracy, call conversion, and assert
    private void assertConvEquals(int precision, float expected, Supplier<Float> conversionCall, float delta) {
        conv.roundDecimal = precision;
        //observability: observe correctness by comparing the returned output to expected
        //controllability: control the rounding num by setting conv.roundDecimal
        float actual = conversionCall.get();
        assertEquals(expected, actual, delta);
    }

    //rounding/accuracy tests using mi to km
    @Test
    public void testRounding() {
        //observability: compare outputs at different accuracies
        //controllability: set precision using conv.roundDecimal

        assertConvEquals(0, 2.0f, () -> conv.convertM2K("1"), 0.0001f);
        assertConvEquals(3, 1.609f, () -> conv.convertM2K("1"), 0.0001f);
    }

    //temperature
    @Test
    public void testF2C_FreezingPoint() {
        assertConvEquals(2, 0.00f, () -> conv.convertF2C("32"), 0.0001f);
    }

    //in to cm
    @Test
    public void testIn2Cm_OneInch() {
        assertConvEquals(2, 2.54f, () -> conv.convertIn2Cm("1"), 0.0001f);
    }

    //ft to m
    @Test
    public void testFt2M_OneFoot() {
        assertConvEquals(4, 0.3048f, () -> conv.convertF2M("1"), 0.0001f);
    }

    //km to m
    @Test
    public void testKm2Mi_OneKm() {
        assertConvEquals(4, 0.6214f, () -> conv.convertK2M("1"), 0.0001f);
    }

    //gal to L
    @Test
    public void testGal2L_OneGallon() {
        assertConvEquals(3, 3.785f, () -> conv.convertG2L("1"), 0.0001f);
    }

    //oz o g
    @Test
    public void testOz2G_OneOunce() {
        assertConvEquals(2, 28.35f, () -> conv.convertOz2G("1"), 0.0001f);
    }

    //kg to lb
    @Test
    public void testKg2Lb_OneKg() {
        assertConvEquals(3, 2.205f, () -> conv.convertK2Lb("1"), 0.0001f);
    }

    //hr to sec
    @Test
    public void testHr2Sec_OneHour() {
        assertConvEquals(0, 3600.0f, () -> conv.convertHr2Sec("1"), 0.0001f);
    }

    //invalid input
    @Test
    public void testInvalidInputThrows_NumberFormatException() {
        //observability: correct error handling by asserting the exception type
        //controllability: force error by providing a non-numeric string

        conv.roundDecimal = 2;
        assertThrows(NumberFormatException.class, () -> conv.convertF2C("abc"));
    }

    //ASSIGNMENT 5
    //mph to kph
    //red: wrote test before convertMph2Kph(), test failed at compile
    //green: added convertMph2Kph() to conversion.java using kph = mph * 1.60934, test passed
    //refactor: added method so passes
    @Test
    public void testMphToKph() {
        conv.roundDecimal = 4;
        double result = conv.convertMph2Kph("10");
        assertEquals(16.0934, result, 0.001);
    }
 
    //kph to mph
    //red: wrote test before convertKph2Mph(), failed
    //green: added convertKph2Mph() using formula mph = kph * 0.621371, test passed
    //refactor: added method so passes
    @Test
    public void testKphToMph() {
        conv.roundDecimal = 4;
        double result = conv.convertKph2Mph("16.0934");
        assertEquals(10.0, result, 0.001);
    }
 
    //Kelvin to Celsius
    //red: wrote test before convertK2C(), failed
    //green: added convertK2C() using formula C = K - 273.15, test passed
    //refactor: added method so passes
    @Test
    public void testKelvinToCelsius() {
        conv.roundDecimal = 4;
        double result = conv.convertK2C("273.15");
        assertEquals(0.0, result, 0.001);
    }
 
    //Celsius to Kelvin
    //red: wrote test before convertC2K(), test failed
    //green: added convertC2K() using formula K = C + 273.15, test passed
    //refactor: added method so passes, used "CK" as the switch key in main() since "C" was already taken by 
    // the existing Celsius to Fahrenheit conversion.
    @Test
    public void testCelsiusToKelvin() {
        conv.roundDecimal = 4;
        double result = conv.convertC2K("0");
        assertEquals(273.15, result, 0.001);
    }

}

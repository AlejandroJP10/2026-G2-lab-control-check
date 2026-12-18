package es.us.dp1.g2_26_27.control_check_2.pricing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import es.us.dp1.g2_26_27.control_check_2.booking.pricing.BookingPriceCalculator;
import es.us.dp1.g2_26_27.control_check_2.booking.pricing.StandardBookingPriceCalculator;

import static org.junit.jupiter.api.Assertions.fail;


public class BookingPriceCalculatorTest {

    // This is your SUT:
    BookingPriceCalculator calculator = new StandardBookingPriceCalculator();

    // Please specify as many tests as you need using structures similar to this:
    @Test
    public void someTest(){
        // TODO: Remove next line and write your code here
        fail();
        // Arrangement / Configuration /Fixture
        // Act / SUT invocation
        //Assertion:
    }



    public void setCalculator(BookingPriceCalculator value){
        this.calculator=value;
    }

}

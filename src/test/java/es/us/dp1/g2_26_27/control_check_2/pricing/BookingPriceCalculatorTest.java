package es.us.dp1.g2_26_27.control_check_2.pricing;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import es.us.dp1.g2_26_27.control_check_2.booking.pricing.BookingPriceCalculator;
import es.us.dp1.g2_26_27.control_check_2.booking.pricing.InvalidBookingException;
import es.us.dp1.g2_26_27.control_check_2.booking.pricing.StandardBookingPriceCalculator;

import static org.junit.jupiter.api.Assertions.fail;


public class BookingPriceCalculatorTest {

    // This is your SUT:
    BookingPriceCalculator calculator = new StandardBookingPriceCalculator();

    // Tarifa usada en todos los casos (la del ejemplo del enunciado)
    private static final double RATE = 20.0;

    // Miércoles 2026-12-16 de 10:00 a 11:30: se cobran 2 horas empezadas -> 40.0 (ejemplo del enunciado)
    @Test
    public void startedHourIsChargedAsAFullHour() throws InvalidBookingException {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 11, 30);
        assertEquals(40.0, calculator.price(RATE, start, end), 0.001);
    }

    // Miércoles de 10:00 a 12:00: exactamente 2 horas -> 40.0 (no se cobra una hora de más)
    @Test
    public void exactHoursAreNotRoundedUp() throws InvalidBookingException {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 12, 0);
        assertEquals(40.0, calculator.price(RATE, start, end), 0.001);
    }

    // Sábado 2026-12-19 de 10:00 a 11:00: recargo del 50% -> 30.0 (ejemplo del enunciado)
    @Test
    public void saturdayHasASurcharge() throws InvalidBookingException {
        LocalDateTime start = LocalDateTime.of(2026, 12, 19, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 19, 11, 0);
        assertEquals(30.0, calculator.price(RATE, start, end), 0.001);
    }

    // Domingo 2026-12-20 de 10:00 a 11:00: recargo del 50% -> 30.0
    @Test
    public void sundayHasASurcharge() throws InvalidBookingException {
        LocalDateTime start = LocalDateTime.of(2026, 12, 20, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 20, 11, 0);
        assertEquals(30.0, calculator.price(RATE, start, end), 0.001);
    }

    // Miércoles de 9:00 a 13:00: justo 4 horas -> descuento del 20% -> 64.0 (ejemplo del enunciado)
    @Test
    public void fourHoursHaveADiscount() throws InvalidBookingException {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 9, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 13, 0);
        assertEquals(64.0, calculator.price(RATE, start, end), 0.001);
    }

    // Miércoles de 10:00 a 13:00: 3 horas -> sin descuento -> 60.0
    @Test
    public void threeHoursHaveNoDiscount() throws InvalidBookingException {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 13, 0);
        assertEquals(60.0, calculator.price(RATE, start, end), 0.001);
    }

    // Sábado de 9:00 a 13:00: 4 horas con recargo y descuento -> 4 * 20 * 1.5 * 0.8 = 96.0
    @Test
    public void weekendSurchargeAndDiscountAreCombined() throws InvalidBookingException {
        LocalDateTime start = LocalDateTime.of(2026, 12, 19, 9, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 19, 13, 0);
        assertEquals(96.0, calculator.price(RATE, start, end), 0.001);
    }

    // Miércoles de 12:00 a 10:00: el fin es anterior al inicio -> excepción (ejemplo del enunciado)
    @Test
    public void endBeforeStartThrowsException() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 12, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 10, 0);
        assertThrows(InvalidBookingException.class, () -> calculator.price(RATE, start, end));
    }

    // Miércoles de 10:00 a 10:00: empieza y termina en el mismo instante -> excepción (ejemplo del enunciado)
    @Test
    public void endEqualToStartThrowsException() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 10, 0);
        assertThrows(InvalidBookingException.class, () -> calculator.price(RATE, start, end));
    }

    // Miércoles 22:00 a jueves 01:00: no empieza y termina el mismo día -> excepción
    @Test
    public void bookingOnDifferentDaysThrowsException() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 22, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 17, 1, 0);
        assertThrows(InvalidBookingException.class, () -> calculator.price(RATE, start, end));
    }



    public void setCalculator(BookingPriceCalculator value){
        this.calculator=value;
    }

}

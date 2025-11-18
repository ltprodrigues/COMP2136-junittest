package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class DateToolkitTest {

    //returns valid days between
    @Test
    void daysBetween_fiveDaysDifference_returns5(){
        assertEquals(5, DateToolkit.daysBetween(
                LocalDate.of(2025,7, 7),
                LocalDate.of(2025, 7, 12)
                ));
    }

    //valid leapYear
    @Test
    void isLeapYear_validLeapYear_returnsTrue(){
        assertTrue(DateToolkit.isLeapYear(2024));
    }

    //invalid LeapYear
    @Test
    void isLeapYear_invalidLeapYear_returnsFalse(){
        assertFalse(DateToolkit.isLeapYear(2021));
    }

    //valid overlap dates
    @Test
    void overlaps_overlappingDates_returnsTrue(){
        assertTrue(DateToolkit.overlaps(
                LocalDate.of(2025,6,17),
                LocalDate.of(2025, 6, 22),
                LocalDate.of(2025,6,15),
                LocalDate.of(2025, 6, 20)
                ));
    }

    //invalid overlap
    @Test
    void overlaps_invalidRange_throwsException(){
        assertThrows(IllegalArgumentException.class, () ->
                DateToolkit.overlaps(
                        LocalDate.of(2025,6,13),
                        LocalDate.of(2025, 6, 1),
                        LocalDate.of(2025,6,19),
                        LocalDate.of(2025, 6, 20)

    ));

    }

}

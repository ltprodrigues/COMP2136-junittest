package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MathToolkitTest {

    //return correct factorial result
    @Test
    void factorial_validInput_returnsCorrect(){
        assertEquals(720, MathToolkit.factorial(6));
    }

    // factorial 0 return 1
    @Test
    void factorial_zero_returnsOne(){
        assertEquals(1, MathToolkit.factorial(0));
    }

    @Test
    void factorial_outOfRange_returnsThrow(){
        assertThrows(IllegalArgumentException.class,
                () -> MathToolkit.factorial(-1));
    }

    //returns correct array average
    @Test
    void mean_validArray_returnsCorrectMean(){
        assertEquals(5.0, MathToolkit.mean(new int[]{5, 7, 3}));
    }

    //null array throws exception
    @Test
    void mean_null_throwsException(){
        assertThrows(IllegalArgumentException.class,
                () -> MathToolkit.mean(null));
    }

    //clamp value inside range
    @Test
    void clamp_insideRange_returnsValue(){
        assertEquals(7, MathToolkit.clamp(7, 3, 9));
    }

    //clamp value returns max
    @Test
    void clamp_outsideRange_returnsMax(){
        assertEquals(15, MathToolkit.clamp(19, 3,15));
    }
}

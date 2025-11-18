package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CartCalculatorTest {

    Item pen;
    Item notebook;

    @BeforeEach
    void setup (){
        pen = new Item ("pen", new BigDecimal("2.50"), 4);
        notebook = new Item("notebook", new BigDecimal("7.50"), 5);
    }

    //sum price returns total
    @Test
    void total_validItem_returnsCorrectTotal(){
        List<Item> items = List.of(pen, notebook);
        assertEquals(new BigDecimal ("47.50"), CartCalculator.total(items));
    }

    //null list
    @Test
    void total_nullList_returnsZero (){
        assertEquals(new BigDecimal("0.00"), CartCalculator.total(null));
    }

    //invalid discount percentage
    @Test
    void applyDiscount_invalidDiscount_throwException (){
        assertThrows(IllegalArgumentException.class,
                () -> CartCalculator.applyDiscount(new BigDecimal("10"), new BigDecimal(101)));
    }

    // valid discount
    @Test
    void applyDiscount_validDiscount_returnsTotal (){
       BigDecimal total = new BigDecimal("50");
       BigDecimal discounted = CartCalculator.applyDiscount
               (new BigDecimal("10"), new BigDecimal(45));

    }

    //null discount
    @Test
    void applyDiscount_null_throwException (){
        assertThrows(IllegalArgumentException.class,
                () -> CartCalculator.applyDiscount(null, new BigDecimal(10)));
    }




}

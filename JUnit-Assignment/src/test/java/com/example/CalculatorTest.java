package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CalculatorTest{

 @Test
 void divideNormal(){
   assertEquals(5, new Calculator().divide(10,2));
 }

 @Test
 void divideByZero(){
   assertThrows(IllegalArgumentException.class,
      ()->new Calculator().divide(10,0));
 }

 @Test
 void multiplyPositive(){
   assertEquals(20,new Calculator().multiply(4,5));
 }

 @Test
 void multiplyNegative(){
   assertEquals(-20,new Calculator().multiply(-4,5));
 }
}

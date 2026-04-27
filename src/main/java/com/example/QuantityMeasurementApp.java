package com.example;

public class QuantityMeasurementApp {

    public static class Feet extends QuantityLength {
        public Feet(double value) {
            super(value, LengthUnit.FEET);
        }
    }

    public static class Inches extends QuantityLength {
        public Inches(double value) {
            super(value, LengthUnit.INCHES);
        }
    }
}

package com.example;

public class QuantityLength {
    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof QuantityLength)) return false;
        QuantityLength that = (QuantityLength) obj;

        double thisValueInInches = this.value * this.unit.getConversionFactorToInches();
        double thatValueInInches = that.value * that.unit.getConversionFactorToInches();

        return Double.compare(thisValueInInches, thatValueInInches) == 0;
    }
}

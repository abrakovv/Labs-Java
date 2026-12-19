package ru.abrakov.lab5.fractions;

public class CachedFraction implements FractionInterface {
    private final Fraction fraction;
    private double cachedValue;
    private boolean cacheValid;
    private int evaluationCount;

    public CachedFraction(Fraction fraction) {
        if (fraction == null) {
            throw new IllegalArgumentException("Дробь не должна быть null.");
        }
        this.fraction = fraction;
        this.cacheValid = false;
        this.evaluationCount = 0;
    }

    @Override
    public double getValue() {
        if (!cacheValid) {
            cachedValue = fraction.getValue();
            cacheValid = true;
            evaluationCount++;
        }
        return cachedValue;
    }

    @Override
    public void setFraction(int numerator, int denominator) {
        fraction.setFraction(numerator, denominator);
        cacheValid = false;
    }

    public boolean isCacheValid() {
        return cacheValid;
    }

    public int getEvaluationCount() {
        return evaluationCount;
    }

    @Override
    public String toString() {
        return fraction + (cacheValid
                ? " (значение в кэше: " + cachedValue + ")"
                : " (кэш не вычислен)");
    }
}

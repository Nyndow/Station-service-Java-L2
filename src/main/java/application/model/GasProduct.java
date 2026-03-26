package application.model;

public class GasProduct {
    private float availableQuantity; // Available quantity of the gas product
    private final float initialAvailableQuantity; // Initial available quantity of the gas product

    public GasProduct(float availableQuantity) {
        this.availableQuantity = availableQuantity;
        this.initialAvailableQuantity = availableQuantity;
    }

    public float getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(float availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public float getInitialAvailableQuantity() {
        return initialAvailableQuantity;
    }
}
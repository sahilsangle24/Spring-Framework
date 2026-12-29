package com.nit;

public class Fuel {

    private long fuelCapacity;
    private String fuelType;

    public Fuel(long fuelCapacity, String fuelType) {
        this.fuelCapacity = fuelCapacity;
        this.fuelType = fuelType;
    }

    public long getFuelCapacity() {
        return fuelCapacity;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public String toString() {
        return "Fuel [fuelCapacity=" + fuelCapacity
                + ", fuelType=" + fuelType + "]";
    }
}
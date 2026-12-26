package com.nit2;

public class Chip {

    private String chipName;

    public void setChipName(String chipName) {
        this.chipName = chipName;
    }

    public String getChipName() {
        return chipName;
    }

    @Override
    public String toString() {
        return "Chip [chipName=" + chipName + "]";
    }
}
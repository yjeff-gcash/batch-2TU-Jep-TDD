package com.example.demo.utilities;

public class ParcelUtil {
    public static double computeVolume(double length, double width, double height) {
        return length * width * height;
    }

    public static double getMultiplier(double volume) {
        // Small Parcel
        if (volume < 1500) {
            return 0.03;
        }
        // Medium Parcel
        if (volume < 2500) {
            return 0.04;
        }
        // Large Parcel
        return 0.05;
    }

    public static void validateParcelParameters(Double length, Double width, Double height) {
        if (length == null) throw new IllegalArgumentException("Length is Missing");
        if (width == null) throw new IllegalArgumentException("Width is Missing");
        if (height == null) throw new IllegalArgumentException("Height is Missing");

        if (Double.isNaN(length)) throw new IllegalArgumentException("Length must be a number");
        if (Double.isNaN(width)) throw new IllegalArgumentException("Width must be a number");
        if (Double.isNaN(height)) throw new IllegalArgumentException("Height must be a number");

        if (length <= 0) throw new IllegalArgumentException("Length must be greater than 0");
        if (width <= 0) throw new IllegalArgumentException("Width must be greater than 0");
        if (height <= 0) throw new IllegalArgumentException("Height must be greater than 0");
    }
}

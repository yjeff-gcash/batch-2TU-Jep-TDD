package com.example.demo.service;

import com.example.demo.service.implementation.ParcelCostServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParcelCostServiceTest {

    private ParcelCostService parcelCostService;

    @BeforeEach
    void setUp() {
        parcelCostService = new ParcelCostServiceImpl();
    }

    @Test
    @Disabled
    @DisplayName("TC-10 Small parcel (volume < 1500)")
    void testSmallParcel() {
        double length = 10;
        double width = 10;
        double height = 10;

        double cost = parcelCostService.computeCost(length, width, height);
        assertEquals(30.0, cost);
    }

    @Test
    @Disabled
    @DisplayName("TC-20 Medium parcel (volume < 2500)")
    void testMediumParcel() {
        double length = 20;
        double width = 10;
        double height = 10;

        double cost = parcelCostService.computeCost(length, width, height);
        assertEquals(80.0, cost);
    }

    @Test
    @Disabled
    @DisplayName("TC-30 Large parcel (volume >= 2500)")
    void testLargeParcel() {
        double length = 30;
        double width = 10;
        double height = 10;

        double cost = parcelCostService.computeCost(length, width, height);
        assertEquals(150.0, cost);
    }

    @Test
    @Disabled
    @DisplayName("TC-40 Volume is exactly 1500 (Should be classified as medium parcel)")
    void testVolumeIsExactly1500() {
        double length = 15;
        double width = 10;
        double height = 10;

        double cost = parcelCostService.computeCost(length, width, height);
        assertEquals(60.0, cost);
    }

    @Test
    @Disabled
    @DisplayName("TC-50 Volume is exactly 2500 (Should be classified as large parcel)")
    void testVolumeIsExactly2500() {
        double length = 25;
        double width = 10;
        double height = 10;

        double cost = parcelCostService.computeCost(length, width, height);
        assertEquals(125.0, cost);
    }

    @Test
    @Disabled
    @DisplayName("TC-60 Length is 0")
    void testLengthIsZero() {
        double length = 0.0;
        double width = 10;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Length must be greater than 0", exception.getMessage());
    }

    @Test
    @Disabled
    @DisplayName("TC-70 Width is 0")
    void testWidthIsZero(){
        double length = 10;
        double width = 0.0;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Width must be greater than 0", exception.getMessage());
    }

    @Test
    @Disabled
    @DisplayName("TC-80 Height is 0")
    void testHeightIsZero(){
        double length = 10;
        double width = 10;
        double height = 0.0;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Height must be greater than 0", exception.getMessage());
    }

    @Test
    @Disabled
    @DisplayName("TC-90 Length is negative")
    void testLengthIsNegative(){
        double length = -1;
        double width = 10;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Length must be greater than 0", exception.getMessage());
    }

    @Test
    @Disabled
    @DisplayName("TC-100 Width is negative")
    void testWidthIsNegative(){
        double length = 10;
        double width = -1;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Width must be greater than 0", exception.getMessage());
    }

    @Test
    @Disabled
    @DisplayName("TC-110 Height is negative")
    void testHeightIsNegative(){
        double length = 10;
        double width = 10;
        double height = -1;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Height must be greater than 0", exception.getMessage());
    }

    @Test
    @DisplayName("TC-120 Length is null")
    void testLengthIsNull(){
        Double length = null;
        double width = 10;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Length is Missing", exception.getMessage());
    }

    @Test
    @DisplayName("TC-130 Width is null")
    void testWidthIsNull(){
        double length = 10;
        Double width = null;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Width is Missing", exception.getMessage());
    }

    @Test
    @DisplayName("TC-140 Height is null")
    void testHeightIsNull(){
        double length = 10;
        double width = 10;
        Double height = null;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Height is Missing", exception.getMessage());
    }

    @Test
    @DisplayName("TC-150 Length is NaN (invalid character)")
    void testLengthIsNaN(){
        double length = Double.NaN;
        double width = 10;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Length must be a number", exception.getMessage());
    }

    @Test
    @DisplayName("TC-160 Width is NaN (invalid character)")
    void testWidthIsNaN(){
        double length = 10;
        double width = Double.NaN;
        double height = 10;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Width must be a number", exception.getMessage());
    }

    @Test
    @DisplayName("TC-170 Height is NaN (invalid character)")
    void testHeightIsNaN(){
        double length = 10;
        double width = 10;
        double height = Double.NaN;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            parcelCostService.computeCost(length, width, height);
        });
        assertEquals("Height must be a number", exception.getMessage());
    }


}

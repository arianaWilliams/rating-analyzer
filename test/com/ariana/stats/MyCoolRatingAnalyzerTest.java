package com.ariana.stats;

import org.junit.Assert;
import org.junit.Test;
import org.stats.AnalyzerConfigurationException;
import org.stats.RatingAnalyzer;

import static org.junit.Assert.assertTrue;

public class MyCoolRatingAnalyzerTest {
    private MyCoolRatingAnalyzer analyzer;

    @Test
    public void testMode_shouldReturnMode_whenGivenAnArrayWithMoreThanOneNumberOnlyOnce() {
        int[] ratings = {3, 5, 4};
        analyzer = new MyCoolRatingAnalyzer(ratings);
        int[] ratingsMode = analyzer.mode();
        int[] expectedMode = {3, 4, 5};
        Assert.assertArrayEquals(expectedMode, ratingsMode);
    }

    @Test
    public void testMode_shouldReturnMode_whenGivenAnArrayWithOneNum() {
        int[] ratings = {4};
        analyzer = new MyCoolRatingAnalyzer(ratings);
        int[] ratingsMode = analyzer.mode();
        int[] expectedMode = {4};
        Assert.assertArrayEquals(expectedMode, ratingsMode);
    }

    @Test
    public void testMode_shouldReturnMode_whenGivenAnArrayWithOnlyOneMode() {
        int[] ratings = {2, 4, 7, 8, 5, 7, 7, 9};
        analyzer = new MyCoolRatingAnalyzer(ratings);
        int[] ratingsMode = analyzer.mode();
        int[] expectedMode = {7};
        Assert.assertArrayEquals(expectedMode, ratingsMode);
    }


    @Test
    public void testMode_shouldReturnMode_whenGivenAnArrayWithMoreThanOneRepeatingNum() {
        int[] ratings = {2, 4, 5, 5, 7, 7, 8, 5, 9};
        analyzer = new MyCoolRatingAnalyzer(ratings);
        int[] ratingsMode = analyzer.mode();
        int[] expectedMode = {5, 7};
        Assert.assertArrayEquals(expectedMode, ratingsMode);
    }

    @Test
    public void testMedian_shouldReturnMedian_whenGivenAnEvenArray() {
        int[] ratings = {2, 4, 5, 5, 7, 7, 8, 9};
        analyzer = new MyCoolRatingAnalyzer(ratings);
        double ratingsMedian = analyzer.median();
        Assert.assertEquals(6.0, ratingsMedian, .001);
    }

    @Test
    public void testMedian_shouldReturnMedian_whenGivenAnOddArray() {
        int[] ratings = {3, 4};
        analyzer = new MyCoolRatingAnalyzer(ratings);
        double ratingsMedian = analyzer.median();
        Assert.assertEquals(3.5, ratingsMedian, .001);
    }

    @Test
    public void testMean_shouldReturnMean_whenGivenAnArray() {
        int[] ratings = {2, 4, 5, 5, 7, 7, 8, 9};
        analyzer = new MyCoolRatingAnalyzer(ratings);
        double ratingsMean = analyzer.mean();
        Assert.assertEquals(5.875, ratingsMean, .001);
    }

    @Test
    public void testRatingAnalyzerImpl_shouldCreateAnInstanceOfRatingAnalyzer_whenSizeNotEmpty()
            throws AnalyzerConfigurationException {
        try {
            int[] ratings = new int[6];
            analyzer = new MyCoolRatingAnalyzer(ratings);
            assertTrue(analyzer instanceof RatingAnalyzer);
        } catch (AnalyzerConfigurationException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testRatingAnalyzerImpl_shouldThrowIllegalArgumentException_whenSizeIsEmptyOrNull()
            throws IllegalArgumentException {
        try {
            int[] ratings = new int[0];
            analyzer = new MyCoolRatingAnalyzer(ratings);
            Assert.fail("Should have thrown IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e instanceof IllegalArgumentException);
            Assert.assertEquals("Invalid size: 0. The ratings array cannot be null or empty.", e.getMessage());
        }
    }


}